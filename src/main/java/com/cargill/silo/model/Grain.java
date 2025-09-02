package com.cargill.silo.model;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "grains")
@Data
public class Grain {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true, nullable = false)
    private String name;
}

