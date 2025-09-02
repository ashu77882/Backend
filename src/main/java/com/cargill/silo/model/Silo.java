package com.cargill.silo.model;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "silos")
@Data
public class Silo {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String location;

    @Column(nullable = false)
    private double maxCapacity; // in tonnes

    private double currentCapacity = 0.0;
}

