package com.example.civic_reporting_system.repository;

import com.example.civic_reporting_system.entity.Complaint;
import com.example.civic_reporting_system.enums.Category;
import com.example.civic_reporting_system.enums.ComplaintStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface ComplaintRepository extends JpaRepository<Complaint, Long> {

    // Complaints by citizen
    List<Complaint> findByCitizenId(Long citizenId);

    // Complaints handled by officer
    List<Complaint> findByOfficerId(Long officerId);

    // Complaints by category
    List<Complaint> findByCategory(Category category);

    // Complaints by status
    List<Complaint> findByStatus(ComplaintStatus status);

    // Complaints by category and status
    List<Complaint> findByCategoryAndStatus(Category category, ComplaintStatus status);

    // Complaints by category created after a specific datetime (useful for time filtering)
    List<Complaint> findByCategoryAndCreatedAtAfter(Category category, LocalDateTime after);

    // Complaints by category created between two datetimes (for more flexible time ranges)
    List<Complaint> findByCategoryAndCreatedAtBetween(Category category, LocalDateTime start, LocalDateTime end);
}
