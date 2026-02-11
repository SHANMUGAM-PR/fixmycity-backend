package com.example.civic_reporting_system.controller;

import com.example.civic_reporting_system.entity.Complaint;
import com.example.civic_reporting_system.enums.Category;
import com.example.civic_reporting_system.enums.ComplaintStatus;
import com.example.civic_reporting_system.service.ComplaintService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@CrossOrigin(origins = "http://localhost:5173")
@RequestMapping("/api/complaints")
public class ComplaintController {

    private final ComplaintService complaintService;

    public ComplaintController(ComplaintService complaintService) {
        this.complaintService = complaintService;
    }

    // ===================== CITIZEN =====================

    /**
     * Create a new complaint
     * Citizens only need to provide:
     * title, description, category, citizenId
     * priority will default to NOT_ASSIGNED
     * status will default to OPEN
     */
    @PostMapping
    public Complaint createComplaint(@RequestBody Complaint complaint) {
        // Ensure priority is null so default NOT_ASSIGNED is set in entity
        complaint.setPriority(null);
        return complaintService.createComplaint(complaint);
    }

    // Get complaints by citizen
    @GetMapping("/citizen/{citizenId}")
    public List<Complaint> getComplaintsByCitizen(@PathVariable Long citizenId) {
        return complaintService.getComplaintsByCitizen(citizenId);
    }

    // ===================== OFFICER =====================

    // Get complaints by category (department wise)
    @GetMapping("/category/{category}")
    public List<Complaint> getComplaintsByCategory(@PathVariable Category category) {
        return complaintService.getComplaintsByCategory(category);
    }

    // Assign officer and expected days
    @PutMapping("/{id}/assign")
    public Complaint assignOfficer(
            @PathVariable Long id,
            @RequestParam Long officerId,
            @RequestParam Integer expectedDays
    ) {
        return complaintService.assignOfficer(id, officerId, expectedDays);
    }

    // Update complaint status
    @PutMapping("/{id}/status")
    public Complaint updateStatus(
            @PathVariable Long id,
            @RequestParam ComplaintStatus status
    ) {
        return complaintService.updateStatus(id, status);
    }

    // ===================== COMMON =====================

    // Get complaint by ID
    @GetMapping("/{id}")
    public Complaint getComplaintById(@PathVariable Long id) {
        return complaintService.getComplaintById(id);
    }

    // Get all complaints (Admin / Common)
    @GetMapping
    public List<Complaint> getAllComplaints() {
        return complaintService.getAllComplaints();
    }

    @GetMapping("/{id}/similar")
    public List<Complaint> getSimilarComplaints(
            @PathVariable Long id,
            @RequestParam(required = false) Long timeHours,       // 24,48,72
            @RequestParam(required = false) Double distanceMeters // 100,500,1000 etc
    ) {
        Complaint base = complaintService.getComplaintById(id);
        return complaintService.findSimilarComplaints(base, timeHours, distanceMeters);
    }


}
