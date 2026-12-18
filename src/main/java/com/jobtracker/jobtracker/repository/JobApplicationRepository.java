
package com.jobtracker.jobtracker.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.jobtracker.jobtracker.entity.JobApplication;

public interface JobApplicationRepository
        extends JpaRepository<JobApplication, Long> {

    // Get all applications belonging to a particular user
    List<JobApplication> findByUser_EmailOrderByIdDesc(String email);

    // Find an application by ID only if it belongs to that user
    Optional<JobApplication> findByIdAndUser_Email(Long id, String email);

    // Search by company name for a particular user
    List<JobApplication> findByUser_EmailAndCompanyNameContainingIgnoreCase(
            String email, String companyName);

    // Filter by status for a particular user
    List<JobApplication> findByUser_EmailAndStatusIgnoreCase(
            String email, String status);

    // Count all applications belonging to a particular user
    long countByUser_Email(String email);

    // Count applications by status for a particular user
    long countByUser_EmailAndStatusIgnoreCase(String email, String status);
}
