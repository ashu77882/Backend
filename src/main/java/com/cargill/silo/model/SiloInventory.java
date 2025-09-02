package com.cargill.silo.model;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Represents the join table that tracks the quantity of a specific grain
 * within a specific silo.
 */
@Entity
@Table(name = "silo_inventory")
@Data
@NoArgsConstructor
public class SiloInventory {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Establishes a many-to-one relationship with the Silo entity.
    // FetchType.LAZY means the associated Silo is only loaded from the database when needed.
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "silo_id", nullable = false)
    private Silo silo;

    // Establishes a many-to-one relationship with the Grain entity.
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "grain_id", nullable = false) // This line was corrected from "nullable."
    private Grain grain;

    @Column(nullable = false)
    private double quantity = 0.0;

    /**
     * Convenience constructor to create a new inventory record.
     * @param silo The parent silo.
     * @param grain The type of grain.
     */
    public SiloInventory(Silo silo, Grain grain) {
        this.silo = silo;
        this.grain = grain;
    }
}

