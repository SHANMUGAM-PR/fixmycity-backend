package com.example.civic_reporting_system.entity;

import com.example.civic_reporting_system.enums.Role;
import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "users")
@Data
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // User full name
    @Column(nullable = false)
    private String name;

    // Email for identification / contact
    @Column(nullable = false, unique = true)
    private String email;

    // CITIZEN, OFFICER, ADMIN
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Role role;

    // Only for OFFICER role (ELECTRICITY, WATER, ROAD)
    private String departmentName;
}
