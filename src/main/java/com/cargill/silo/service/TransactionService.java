package com.cargill.silo.service;

import com.cargill.silo.dto.TransactionRequestDto;
import com.cargill.silo.exception.BusinessLogicException;
import com.cargill.silo.exception.ResourceNotFoundException;
import com.cargill.silo.model.*;
import com.cargill.silo.repository.GrainRepository;
import com.cargill.silo.repository.SiloInventoryRepository;
import com.cargill.silo.repository.SiloRepository;
import com.cargill.silo.repository.TransactionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class TransactionService {

    @Autowired
    private SiloRepository siloRepository;
    @Autowired
    private GrainRepository grainRepository;
    @Autowired
    private TransactionRepository transactionRepository;
    @Autowired
    private SiloInventoryRepository inventoryRepository;

    @Transactional
    public Transaction receiveGrain(TransactionRequestDto request) {
        Silo silo = siloRepository.findById(request.getSiloId())
                .orElseThrow(() -> new ResourceNotFoundException("Silo not found with id: " + request.getSiloId()));
        Grain grain = grainRepository.findById(request.getGrainId())
                .orElseThrow(() -> new ResourceNotFoundException("Grain not found with id: " + request.getGrainId()));

        if (silo.getCurrentCapacity() + request.getQuantity() > silo.getMaxCapacity()) {
            throw new BusinessLogicException("Transaction failed: Silo capacity exceeded.");
        }

        silo.setCurrentCapacity(silo.getCurrentCapacity() + request.getQuantity());

        SiloInventory inventory = inventoryRepository.findBySiloAndGrain(silo, grain)
                .orElse(new SiloInventory(silo, grain));
        inventory.setQuantity(inventory.getQuantity() + request.getQuantity());

        siloRepository.save(silo);
        inventoryRepository.save(inventory);

        Transaction transaction = new Transaction();
        transaction.setSilo(silo);
        transaction.setGrain(grain);
        transaction.setQuantity(request.getQuantity());
        transaction.setType(TransactionType.RECEIVE);
        return transactionRepository.save(transaction);
    }

    @Transactional
    public Transaction shipGrain(TransactionRequestDto request) {
        Silo silo = siloRepository.findById(request.getSiloId())
                .orElseThrow(() -> new ResourceNotFoundException("Silo not found with id: " + request.getSiloId()));
        Grain grain = grainRepository.findById(request.getGrainId())
                .orElseThrow(() -> new ResourceNotFoundException("Grain not found with id: " + request.getGrainId()));

        SiloInventory inventory = inventoryRepository.findBySiloAndGrain(silo, grain)
                .orElseThrow(() -> new BusinessLogicException("Transaction failed: No inventory of " + grain.getName() + " found in silo."));

        if (inventory.getQuantity() < request.getQuantity()) {
            throw new BusinessLogicException("Transaction failed: Insufficient quantity of " + grain.getName() + " in silo.");
        }

        silo.setCurrentCapacity(silo.getCurrentCapacity() - request.getQuantity());
        inventory.setQuantity(inventory.getQuantity() - request.getQuantity());

        siloRepository.save(silo);
        inventoryRepository.save(inventory);

        Transaction transaction = new Transaction();
        transaction.setSilo(silo);
        transaction.setGrain(grain);
        transaction.setQuantity(request.getQuantity());
        transaction.setType(TransactionType.SHIP);
        return transactionRepository.save(transaction);
    }
}
