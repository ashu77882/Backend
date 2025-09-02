package com.cargill.silo.controller;

import com.cargill.silo.dto.GrainDto;
import com.cargill.silo.model.Grain;
import com.cargill.silo.service.GrainService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/grains")
public class GrainController {

    @Autowired
    private GrainService grainService;

    @PostMapping
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Grain> createGrain(@Valid @RequestBody GrainDto grainDto) {
        return new ResponseEntity<>(grainService.createGrain(grainDto), HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<Grain>> getAllGrains() {
        return ResponseEntity.ok(grainService.getAllGrains());
    }
}

