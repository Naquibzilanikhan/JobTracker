
package com.jobtracker.jobtracker.service;

import java.time.LocalDate;
import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.jobtracker.jobtracker.entity.EmailNotification;
import com.jobtracker.jobtracker.entity.JobApplication;
import com.jobtracker.jobtracker.entity.User;
import com.jobtracker.jobtracker.repository.EmailNotificationRepository;
import com.jobtracker.jobtracker.repository.JobApplicationRepository;

@Service
public class EmailReminderScheduler {

    private static final Logger logger =
            LoggerFactory.getLogger(EmailReminderScheduler.class);

    private final JobApplicationRepository applicationRepository;
    private final EmailNotificationRepository notificationRepository;
    private final EmailService emailService;

    public EmailReminderScheduler(
            JobApplicationRepository applicationRepository,
            EmailNotificationRepository notificationRepository,
            EmailService emailService) {

        this.applicationRepository = applicationRepository;
        this.notificationRepository = notificationRepository;
        this.emailService = emailService;
    }

    // Runs every day at 9:00 AM Indian Standard Time.
    @Scheduled(cron = "0 0 9 * * *", zone = "Asia/Kolkata")
    public void sendDailyReminders() {

        LocalDate today = LocalDate.now(
                java.time.ZoneId.of("Asia/Kolkata"));

        logger.info("Starting daily job application reminder process.");

        List<JobApplication> applications =
                applicationRepository.findAll();

        for (JobApplication application : applications) {

            try {

                // Check follow-up date.
                LocalDate followUpDate =
                        application.getFollowUpDate();

                if (followUpDate == null ||
                        followUpDate.isAfter(today)) {
                    continue;
                }

                // Skip completed applications.
                String status = application.getStatus();

                if (status != null) {

                    String normalizedStatus = status.trim();

                    if (normalizedStatus.equalsIgnoreCase("Selected")
                            || normalizedStatus.equalsIgnoreCase("Rejected")) {

                        continue;
                    }
                }

                Long applicationId = application.getId();

                // Prevent duplicate reminder emails.
                boolean alreadySent =
                        notificationRepository
                                .existsByApplicationIdAndReminderDate(
                                        applicationId,
                                        followUpDate);

                if (alreadySent) {
                    continue;
                }

                // Find the application owner.
                User user = application.getUser();

                if (user == null ||
                        user.getEmail() == null ||
                        user.getEmail().isBlank()) {

                    logger.warn(
                            "No user email found for application ID {}",
                            applicationId);

                    continue;
                }

                // Send reminder email.
                emailService.sendReminderEmail(
                        user.getEmail(),
                        application.getCompanyName(),
                        application.getJobTitle(),
                        followUpDate.toString()
                );

                // Save notification only after successful email sending.
                EmailNotification notification =
                        new EmailNotification();

                notification.setApplicationId(applicationId);
                notification.setUserId(user.getId());
                notification.setReminderDate(followUpDate);

                notificationRepository.save(notification);

                logger.info(
                        "Reminder email sent successfully for application ID {}",
                        applicationId);

            } catch (Exception exception) {

                logger.error(
                        "Failed to send reminder for application ID {}",
                        application.getId(),
                        exception);
            }
        }

        logger.info("Daily job application reminder process completed.");
    }
}
