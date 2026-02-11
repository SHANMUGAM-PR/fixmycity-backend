package com.example.civic_reporting_system.service;

import com.example.civic_reporting_system.entity.Complaint;
import com.example.civic_reporting_system.enums.Category;
import com.example.civic_reporting_system.enums.ComplaintStatus;
import com.example.civic_reporting_system.repository.ComplaintRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class ComplaintService {

    private final ComplaintRepository complaintRepository;

    public ComplaintService(ComplaintRepository complaintRepository) {
        this.complaintRepository = complaintRepository;
    }

    // ===================== CITIZEN =====================

    /**
     * Citizen creates a complaint
     */
    public Complaint createComplaint(Complaint complaint) {
        return complaintRepository.save(complaint);
    }

    /**
     * Get all complaints created by a specific citizen
     */
    public List<Complaint> getComplaintsByCitizen(Long citizenId) {
        return complaintRepository.findByCitizenId(citizenId);
    }

    // ===================== OFFICER =====================

    /**
     * Officer views complaints by category (department)
     */
    public List<Complaint> getComplaintsByCategory(Category category) {
        return complaintRepository.findByCategory(category);
    }

    /**
     * Officer assigns expected days and himself to a complaint
     */
    public Complaint assignOfficer(Long complaintId, Long officerId, Integer expectedDays) {
        Complaint complaint = getComplaintById(complaintId);
        complaint.setOfficerId(officerId);
        complaint.setExpectedDays(expectedDays);
        complaint.setStatus(ComplaintStatus.IN_PROGRESS);
        return complaintRepository.save(complaint);
    }

    /**
     * Officer updates complaint status
     */
    public Complaint updateStatus(Long complaintId, ComplaintStatus status) {
        Complaint complaint = getComplaintById(complaintId);
        complaint.setStatus(status);
        return complaintRepository.save(complaint);
    }

    // ===================== COMMON =====================

    /**
     * Get a single complaint by ID
     */
    public Complaint getComplaintById(Long id) {
        return complaintRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Complaint not found with id: " + id));
    }

    /**
     * Admin / Common - get all complaints
     */
    public List<Complaint> getAllComplaints() {
        return complaintRepository.findAll();
    }

    // ===================== SIMILAR COMPLAINTS =====================

    /**
     * Find similar complaints based on:
     * 1. Same category
     * 2. Exclude current complaint
     * 3. Filter by time (hours)
     * 4. Filter by distance (meters)
     */
    public List<Complaint> findSimilarComplaints(Complaint baseComplaint, Long timeHours, Double distanceMeters) {

        LocalDateTime now = baseComplaint.getCreatedAt();
        LocalDateTime minTime = timeHours != null ? now.minusHours(timeHours) : null;

        // Step 1: Fetch complaints in the same category and after minTime if provided
        List<Complaint> filteredByCategoryAndTime;
        if (minTime != null) {
            filteredByCategoryAndTime = complaintRepository.findByCategoryAndCreatedAtAfter(
                    baseComplaint.getCategory(), minTime
            );
        } else {
            filteredByCategoryAndTime = complaintRepository.findByCategory(baseComplaint.getCategory());
        }

        // Step 2: Filter out the base complaint
        filteredByCategoryAndTime = filteredByCategoryAndTime.stream()
                .filter(c -> !c.getId().equals(baseComplaint.getId()))
                .collect(Collectors.toList());

        // Step 3: Distance filtering using Haversine formula
        if (distanceMeters != null && baseComplaint.getLatitude() != null && baseComplaint.getLongitude() != null) {
            filteredByCategoryAndTime = filteredByCategoryAndTime.stream()
                    .filter(c -> c.getLatitude() != null && c.getLongitude() != null)
                    .filter(c -> haversine(baseComplaint.getLatitude(), baseComplaint.getLongitude(),
                            c.getLatitude(), c.getLongitude()) <= distanceMeters)
                    .collect(Collectors.toList());
        }

        return filteredByCategoryAndTime;
    }

    /**
     * Haversine formula to calculate distance between two lat/lon points in meters
     */
    private double haversine(double lat1, double lon1, double lat2, double lon2) {
        final int R = 6371000; // Radius of Earth in meters
        double dLat = Math.toRadians(lat2 - lat1);
        double dLon = Math.toRadians(lon2 - lon1);
        double a = Math.sin(dLat / 2) * Math.sin(dLat / 2) +
                Math.cos(Math.toRadians(lat1)) * Math.cos(Math.toRadians(lat2)) *
                        Math.sin(dLon / 2) * Math.sin(dLon / 2);
        double c = 2 * Math.atan2(Math.sqrt(a), Math.sqrt(1 - a));
        return R * c;
    }
}
