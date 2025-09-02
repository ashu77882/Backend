package com.cargill.silo.service;

import com.cargill.silo.dto.InventoryReportDto;
import com.cargill.silo.dto.SiloDto;
import com.cargill.silo.exception.ResourceNotFoundException;
import com.cargill.silo.model.Silo;
import com.cargill.silo.model.SiloInventory;
import com.cargill.silo.repository.SiloInventoryRepository;
import com.cargill.silo.repository.SiloRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional; // <-- IMPORT THIS

import java.util.List;

@Service
public class SiloService {
    @Autowired
    private SiloRepository siloRepository;

    @Autowired
    private SiloInventoryRepository siloInventoryRepository;

    public Silo createSilo(SiloDto siloDto) {
        Silo silo = new Silo();
        silo.setLocation(siloDto.getLocation());
        silo.setMaxCapacity(siloDto.getMaxCapacity());
        return siloRepository.save(silo);
    }

    public List<Silo> getAllSilos() {
        return siloRepository.findAll();
    }

    public Silo getSiloById(Long id) {
        return siloRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Silo not found with id: " + id));
    }

    // THE FIX: Add this annotation to keep the database session open.
    @Transactional(readOnly = true)
    public InventoryReportDto getInventoryReport(Long siloId) {
        // 1. Find the silo or throw an exception if it doesn't exist.
        Silo silo = getSiloById(siloId);

        // 2. Use the correct repository to find all inventory records for that silo.
        List<SiloInventory> inventoryList = siloInventoryRepository.findBySilo(silo);

        // 3. Create the report DTO. This will now work because the session is open.
        return new InventoryReportDto(silo, inventoryList);
    }
}

