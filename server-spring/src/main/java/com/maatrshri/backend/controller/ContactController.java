package com.maatrshri.backend.controller;

import com.maatrshri.backend.entity.Contact;
import com.maatrshri.backend.repository.ContactRepository;
import com.maatrshri.backend.service.EmailService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api")
public class ContactController {

    private final ContactRepository contactRepo;
    private final EmailService emailService;

    public ContactController(ContactRepository contactRepo, EmailService emailService) {
        this.contactRepo = contactRepo;
        this.emailService = emailService;
    }

    /**
     * POST /api/contact — Public contact form submission.
     * Saves to DB + sends HR notification & user confirmation emails.
     */
    @PostMapping("/contact")
    public ResponseEntity<?> submitContact(@RequestBody Map<String, String> body) {
        String name = body.get("name");
        String email = body.get("email");
        String subject = body.get("subject");
        String message = body.get("message");

        if (name == null || email == null || message == null) {
            return ResponseEntity.badRequest()
                    .body(Map.of("error", "Name, email, and message are required."));
        }

        try {
            Contact contact = Contact.builder()
                    .name(name)
                    .email(email)
                    .subject(subject)
                    .message(message)
                    .build();
            contactRepo.save(contact);

            String hrSubject = "New Contact Query: " + (subject != null ? subject : "General Inquiry");
            String hrBody = "You have received a new contact submission.\n\n"
                    + "Name: " + name + "\n"
                    + "Email: " + email + "\n"
                    + "Subject: " + subject + "\n"
                    + "Message: " + message;

            String userSubject = "We have received your message - WhiteCircle Group";
            String userBody = "Hi " + name + ",\n\n"
                    + "Thank you for reaching out to us. We have received your message and our team will get back to you shortly.\n\n"
                    + "Best regards,\nWhiteCircle Group";

            emailService.sendHrAndUserEmails(email, hrSubject, hrBody, userSubject, userBody);

            return ResponseEntity.ok(
                    Map.of("message", "Saved to MongoDB and emails sent. Thank you for reaching out!"));
        } catch (Exception e) {
            return ResponseEntity.internalServerError()
                    .body(Map.of("error", "Database or Email error ❌"));
        }
    }
}
