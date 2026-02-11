package com.example.civic_reporting_system.entity;

import com.example.civic_reporting_system.enums.Category;
import com.example.civic_reporting_system.enums.ComplaintStatus;
import com.example.civic_reporting_system.enums.Priority;
import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDateTime;

@Entity
@Table(name = "complaints")
@Data
public class Complaint {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Short title of the problem
    @Column(nullable = false)
    private String title;

    // Detailed description of the problem
    @Column(nullable = false, length = 1000)
    private String description;

    // ELECTRICITY, WATER, ROAD
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Category category;

    // LOW, MEDIUM, HIGH, NOT_ASSIGNED
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Priority priority;

    // OPEN, IN_PROGRESS, SOLVED
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private ComplaintStatus status;

    // Number of days requested by officer to solve
    private Integer expectedDays;

    // Citizen who raised the complaint
    @Column(nullable = false)
    private Long citizenId;

    // Officer handling the complaint (nullable initially)
    private Long officerId;

    // 📍 Location coordinates (NEW)
    @Column
    private Double latitude;

    @Column
    private Double longitude;

    // Auto timestamps
    @Column(updatable = false)
    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;

    // Automatically set timestamps and default values
    @PrePersist
    public void onCreate() {
        this.createdAt = LocalDateTime.now();
        this.status = ComplaintStatus.OPEN;

        // Default priority
        if (this.priority == null) {
            this.priority = Priority.NOT_ASSIGNED;
        }
    }

    @PreUpdate
    public void onUpdate() {
        this.updatedAt = LocalDateTime.now();
    }
}
