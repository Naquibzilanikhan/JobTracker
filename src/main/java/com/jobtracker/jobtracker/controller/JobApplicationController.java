
package com.jobtracker.jobtracker.controller;

import java.util.List;

import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.jobtracker.jobtracker.dto.DashboardSummary;
import com.jobtracker.jobtracker.entity.JobApplication;
import com.jobtracker.jobtracker.service.JobApplicationService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/applications")
public class JobApplicationController {

    private final JobApplicationService service;

    public JobApplicationController(JobApplicationService service) {
        this.service = service;
    }

    // Create a new job application
    @PostMapping
    public JobApplication saveApplication(
            @Valid @RequestBody JobApplication application,
            Authentication authentication) {

        String email = authentication.getName();

        return service.saveApplication(application, email);
    }

    // Get all applications belonging to the logged-in user
    @GetMapping
    public List<JobApplication> getAllApplications(
            Authentication authentication) {

        String email = authentication.getName();

        return service.getAllApplications(email);
    }

    // Search applications by status
    @GetMapping("/search/status")
    public List<JobApplication> searchByStatus(
            @RequestParam String status,
            Authentication authentication) {

        String email = authentication.getName();

        return service.searchByStatus(status, email);
    }

    // Search applications by company name
    @GetMapping("/search")
    public List<JobApplication> searchByCompanyName(
            @RequestParam String companyName,
            Authentication authentication) {

        String email = authentication.getName();

        return service.searchByCompanyName(companyName, email);
    }

    // Get dashboard summary
    @GetMapping("/dashboard")
    public DashboardSummary getDashboardSummary(
            Authentication authentication) {

        String email = authentication.getName();

        return service.getDashboardSummary(email);
    }
    
 // Get one application by ID
    @GetMapping("/{id}")
    public JobApplication getApplicationById(
            @PathVariable Long id,
            Authentication authentication) {

        String email = authentication.getName();

        return service.getApplicationById(id, email);
    }
    // Delete a job application
    @DeleteMapping("/{id}")
    public String deleteApplication(
            @PathVariable Long id,
            Authentication authentication) {

        String email = authentication.getName();

        service.deleteApplication(id, email);

        return "Job application deleted successfully!";
    }

    // Update an existing job application
    @PutMapping("/{id}")
    public JobApplication updateApplication(
            @PathVariable Long id,
            @Valid @RequestBody JobApplication application,
            Authentication authentication) {

        String email = authentication.getName();

        return service.updateApplication(id, application, email);
    }
}
