package com.example.civic_reporting_system.entity;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "departments")
@Data
public class Department {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Department name like ELECTRICITY, WATER, ROAD
    @Column(nullable = false, unique = true)
    private String name;

    // Optional description
    private String description;
}
