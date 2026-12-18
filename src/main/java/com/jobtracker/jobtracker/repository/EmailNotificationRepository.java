
package com.jobtracker.jobtracker.repository;

import java.time.LocalDate;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.jobtracker.jobtracker.entity.EmailNotification;

@Repository
public interface EmailNotificationRepository
        extends JpaRepository<EmailNotification, Long> {

    boolean existsByApplicationIdAndReminderDate(
            Long applicationId,
            LocalDate reminderDate
    );
}
