package com.cargill.silo.controller;

import com.cargill.silo.dto.InventoryReportDto;
import com.cargill.silo.dto.SiloDto;
import com.cargill.silo.model.Silo;
import com.cargill.silo.service.SiloService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/silos")
public class SiloController {
    @Autowired
    private SiloService siloService;

    @PostMapping
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Silo> createSilo(@Valid @RequestBody SiloDto siloDto) {
        return new ResponseEntity<>(siloService.createSilo(siloDto), HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<Silo>> getAllSilos() {
        return ResponseEntity.ok(siloService.getAllSilos());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Silo> getSiloById(@PathVariable Long id) {
        return ResponseEntity.ok(siloService.getSiloById(id));
    }

    @GetMapping("/{id}/inventory")
    public ResponseEntity<InventoryReportDto> getInventoryReport(@PathVariable Long id) {
        return ResponseEntity.ok(siloService.getInventoryReport(id));
    }
}

