
package com.jobtracker.jobtracker.service;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.jobtracker.jobtracker.dto.DashboardSummary;
import com.jobtracker.jobtracker.entity.JobApplication;
import com.jobtracker.jobtracker.entity.User;
import com.jobtracker.jobtracker.exception.ResourceNotFoundException;
import com.jobtracker.jobtracker.repository.JobApplicationRepository;
import com.jobtracker.jobtracker.repository.UserRepository;

@Service
public class JobApplicationService {

    private final JobApplicationRepository repository;
    private final UserRepository userRepository;

    public JobApplicationService(
            JobApplicationRepository repository,
            UserRepository userRepository) {

        this.repository = repository;
        this.userRepository = userRepository;
    }

    // Get the user from the logged-in user's email
    private User getUserByEmail(String email) {

        return userRepository.findByEmail(email)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.UNAUTHORIZED,
                        "User not found"));
    }

    // Find an application only if it belongs to the logged-in user
    private JobApplication getUserApplication(Long id, String email) {

        return repository.findByIdAndUser_Email(id, email)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Job application not found"));
    }

    // Save a new job application
    public JobApplication saveApplication(
            JobApplication application, String email) {

        User user = getUserByEmail(email);

        application.setUser(user);

        return repository.save(application);
    }

    // Get all applications belonging to the logged-in user
    public List<JobApplication> getAllApplications(String email) {

        return repository.findByUser_EmailOrderByIdDesc(email);
    }

    // Search applications by company name
    public List<JobApplication> searchByCompanyName(
            String companyName, String email) {

        return repository
                .findByUser_EmailAndCompanyNameContainingIgnoreCase(
                        email, companyName);
    }

    // Search applications by status
    public List<JobApplication> searchByStatus(
            String status, String email) {

        return repository
                .findByUser_EmailAndStatusIgnoreCase(email, status);
    }

    // Count applications by status for a particular user
    public long getCountByStatus(String status, String email) {

        return repository
                .countByUser_EmailAndStatusIgnoreCase(status, email);
    }

    // Get dashboard summary for the logged-in user
    public DashboardSummary getDashboardSummary(String email) {

        long total = repository.countByUser_Email(email);
        long applied = getCountByStatus("Applied", email);
        long interview = getCountByStatus("Interview", email);
        long selected = getCountByStatus("Selected", email);
        long rejected = getCountByStatus("Rejected", email);

        return new DashboardSummary(
                total,
                applied,
                interview,
                selected,
                rejected
        );
    }

    // Delete an application only if it belongs to the logged-in user
    public void deleteApplication(Long id, String email) {

        JobApplication application = getUserApplication(id, email);

        repository.delete(application);
    }

    // Get one application belonging to the logged-in user
    public JobApplication getApplicationById(Long id, String email) {

        return getUserApplication(id, email);
    }

    // Update an application only if it belongs to the logged-in user
    public JobApplication updateApplication(
            Long id,
            JobApplication updatedApplication,
            String email) {

        JobApplication existingApplication =
                getUserApplication(id, email);

        existingApplication.setCompanyName(
                updatedApplication.getCompanyName());

        existingApplication.setJobTitle(
                updatedApplication.getJobTitle());

        existingApplication.setLocation(
                updatedApplication.getLocation());

        existingApplication.setAppliedDate(
                updatedApplication.getAppliedDate());

        existingApplication.setStatus(
                updatedApplication.getStatus());

        existingApplication.setNotes(
                updatedApplication.getNotes());

        existingApplication.setFollowUpDate(
                updatedApplication.getFollowUpDate());

        return repository.save(existingApplication);
    }
}
