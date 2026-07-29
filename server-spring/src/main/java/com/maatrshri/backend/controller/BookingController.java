package com.maatrshri.backend.controller;

import com.maatrshri.backend.service.EmailService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api")
public class BookingController {

    private final EmailService emailService;

    public BookingController(EmailService emailService) {
        this.emailService = emailService;
    }

    /**
     * POST /api/book — Book a consultation.
     * Sends HR notification + user confirmation emails (no DB save, matching original Express behavior).
     */
    @PostMapping("/book")
    public ResponseEntity<?> bookConsultation(@RequestBody Map<String, String> body) {
        String name = body.get("name");
        String email = body.get("email");
        String phone = body.get("phone");
        String company = body.get("company");
        String date = body.get("date");
        String service = body.get("service");
        String requirements = body.get("requirements");

        if (name == null || email == null || service == null || date == null) {
            return ResponseEntity.badRequest()
                    .body(Map.of("error", "Name, email, service, and date are required."));
        }

        String hrSubject = "New Consultation Booking: " + service + " from " + name;
        String hrBody = "New consultancy booking received.\n\n"
                + "Name: " + name + "\n"
                + "Email: " + email + "\n"
                + "Phone: " + phone + "\n"
                + "Company: " + company + "\n"
                + "Service: " + service + "\n"
                + "Preferred Date: " + date + "\n"
                + "Requirements: " + (requirements != null ? requirements : "None");

        String userSubject = "Consultation Booking Confirmation - WhiteCircle Group";
        String userBody = "Hi " + name + ",\n\n"
                + "Your consultation booking for \"" + service + "\" has been received. "
                + "Our team will review your request and contact you to confirm the time.\n\n"
                + "Best regards,\nWhiteCircle Group";

        emailService.sendHrAndUserEmails(email, hrSubject, hrBody, userSubject, userBody);

        return ResponseEntity.ok(
                Map.of("message", "Your consultation has been booked successfully! We will contact you soon."));
    }
}
