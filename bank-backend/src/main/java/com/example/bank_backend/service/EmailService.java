package com.example.bank_backend.service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

@Service
public class EmailService {

    private static final Logger log = LoggerFactory.getLogger(EmailService.class);

    private final JavaMailSender mailSender;

    @Value("${spring.mail.username}")
    private String fromEmail;

    public EmailService(JavaMailSender mailSender) {
        this.mailSender = mailSender;
    }

    @Async
    public void sendPasswordResetEmail(String toEmail, String resetToken) {
        try {
            SimpleMailMessage message = new SimpleMailMessage();
            message.setFrom(fromEmail);
            message.setTo(toEmail);
            message.setSubject("Your Bank Password Reset Request");
            message.setText(
                    "Hello,\n\n" +
                            "We received a request to reset your digital banking password.\n\n" +
                            "Your password reset token is: " + resetToken + "\n\n" +
                            "This token will expire in 15 minutes.\n\n" +
                            "If you did not make this request, please contact customer support immediately."
            );

            mailSender.send(message);
            log.info("Password reset email sent successfully to: {}", toEmail);

        } catch (Exception ex) {
            log.error("Failed to send real SMTP email via {}: {}", fromEmail, ex.getMessage());
            // Fallback console log so you can continue testing locally even if SMTP is misconfigured
            log.info("[FALLBACK MOCK EMAIL] Token for {}: {}", toEmail, resetToken);
        }
    }
}