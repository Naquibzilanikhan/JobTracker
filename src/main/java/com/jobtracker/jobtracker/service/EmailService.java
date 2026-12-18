
package com.jobtracker.jobtracker.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
public class EmailService {

    @Autowired
    private JavaMailSender mailSender;

    public void sendEmail(String to, String subject, String body) {

        SimpleMailMessage message = new SimpleMailMessage();

        message.setTo(to);
        message.setSubject(subject);
        message.setText(body);

        mailSender.send(message);
    }

    public void sendReminderEmail(
            String to,
            String companyName,
            String jobTitle,
            String followUpDate) {

        String subject = "JobTracker - Follow-up Reminder";

        String body =
                "Hello,\n\n"
                + "This is a reminder from JobTracker.\n\n"
                + "Company: " + companyName + "\n"
                + "Job Title: " + jobTitle + "\n"
                + "Follow-up Date: " + followUpDate + "\n\n"
                + "Please follow up on your job application.\n\n"
                + "Regards,\n"
                + "JobTracker";

        sendEmail(to, subject, body);
    }
}
