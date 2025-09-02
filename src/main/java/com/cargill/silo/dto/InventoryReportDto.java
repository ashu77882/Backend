package com.cargill.silo.dto;

import com.cargill.silo.model.Silo;
import com.cargill.silo.model.SiloInventory;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Data
@NoArgsConstructor
public class InventoryReportDto {
    private Long siloId;
    private String location;
    private double maxCapacity;
    private double currentCapacity;
    private Map<String, Double> grainInventory;

    public InventoryReportDto(Silo silo, List<SiloInventory> inventoryList) {
        this.siloId = silo.getId();
        this.location = silo.getLocation();
        this.maxCapacity = silo.getMaxCapacity();
        this.currentCapacity = silo.getCurrentCapacity();
        this.grainInventory = inventoryList.stream()
                .collect(Collectors.toMap(
                        item -> item.getGrain().getName(),
                        SiloInventory::getQuantity
                ));
    }
}

