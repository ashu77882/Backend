package com.cargill.silo.service;

import com.cargill.silo.dto.GrainDto;
import com.cargill.silo.exception.BusinessLogicException;
import com.cargill.silo.model.Grain;
import com.cargill.silo.repository.GrainRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class GrainService {

    @Autowired
    private GrainRepository grainRepository;

    public Grain createGrain(GrainDto grainDto) {
        if (grainRepository.findByName(grainDto.getName()).isPresent()) {
            throw new BusinessLogicException("Grain with name '" + grainDto.getName() + "' already exists.");
        }
        Grain grain = new Grain();
        grain.setName(grainDto.getName());
        return grainRepository.save(grain);
    }

    public List<Grain> getAllGrains() {
        return grainRepository.findAll();
    }
}
