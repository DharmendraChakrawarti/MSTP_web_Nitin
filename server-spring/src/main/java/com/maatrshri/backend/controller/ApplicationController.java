package com.maatrshri.backend.controller;

import com.maatrshri.backend.entity.Application;
import com.maatrshri.backend.repository.ApplicationRepository;
import com.maatrshri.backend.service.EmailService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Map;

@RestController
@RequestMapping("/api")
public class ApplicationController {

    private final ApplicationRepository applicationRepo;
    private final EmailService emailService;

    public ApplicationController(ApplicationRepository applicationRepo, EmailService emailService) {
        this.applicationRepo = applicationRepo;
        this.emailService = emailService;
    }

    /**
     * POST /api/apply — Submit a job application.
     * Saves to DB + sends HR notification & candidate confirmation emails.
     */
    @PostMapping("/apply")
    public ResponseEntity<?> apply(@RequestBody Map<String, String> body) {
        String jobTitle = body.get("jobTitle");
        String jobId = body.get("jobId");
        String firstName = body.get("firstName");
        String lastName = body.get("lastName");
        String email = body.get("email");
        String countryCode = body.getOrDefault("countryCode", "+91");
        String phone = body.get("phone");
        String country = body.get("country");
        String city = body.get("city");
        String resumeName = body.getOrDefault("resumeName", "Resume.pdf");
        String coverLetter = body.get("coverLetter");
        String githubUrl = body.get("githubUrl");
        String linkedinUrl = body.get("linkedinUrl");

        if (firstName == null || lastName == null || email == null || phone == null
                || country == null || city == null || jobTitle == null) {
            return ResponseEntity.badRequest()
                    .body(Map.of("error",
                            "First Name, Last Name, Email, Phone, Country, City, and Job Title are required."));
        }

        try {
            Application app = Application.builder()
                    .jobTitle(jobTitle)
                    .jobId(jobId)
                    .firstName(firstName)
                    .lastName(lastName)
                    .email(email)
                    .countryCode(countryCode)
                    .phone(phone)
                    .country(country)
                    .city(city)
                    .resumeName(resumeName)
                    .coverLetter(coverLetter)
                    .githubUrl(githubUrl)
                    .linkedinUrl(linkedinUrl)
                    .build();

            applicationRepo.save(app);

            String candidateName = firstName + " " + lastName;
            String fullPhone = countryCode + " " + phone;
            String now = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));

            String hrSubject = "New Job Application: " + jobTitle + " from " + candidateName;
            String hrBody = "You have received a new job application.\n\n"
                    + "Position: " + jobTitle + " (ID: " + (jobId != null ? jobId : "N/A") + ")\n"
                    + "Candidate Name: " + candidateName + "\n"
                    + "Email: " + email + "\n"
                    + "Phone: " + fullPhone + "\n"
                    + "Location: " + city + ", " + country + "\n"
                    + "Resume File: " + resumeName + "\n"
                    + "GitHub: " + (githubUrl != null ? githubUrl : "N/A") + "\n"
                    + "LinkedIn: " + (linkedinUrl != null ? linkedinUrl : "N/A") + "\n"
                    + "Cover Letter: " + (coverLetter != null ? coverLetter : "N/A") + "\n\n"
                    + "Applied Date: " + now;

            String userSubject = "Application Received: " + jobTitle + " - MAATRSHRI Group";
            String userBody = "Dear " + candidateName + ",\n\n"
                    + "Thank you for applying for the " + jobTitle + " position at MAATRSHRI Group.\n\n"
                    + "We have successfully received your application. Our talent acquisition team will "
                    + "carefully review your qualifications and contact you if your profile matches our requirements.\n\n"
                    + "Application Summary:\n"
                    + "- Position: " + jobTitle + "\n"
                    + "- Name: " + candidateName + "\n"
                    + "- Email: " + email + "\n"
                    + "- Contact: " + fullPhone + "\n"
                    + "- Location: " + city + ", " + country + "\n\n"
                    + "Best regards,\nHR & Recruitment Team\nMAATRSHRI Group";

            emailService.sendHrAndUserEmails(email, hrSubject, hrBody, userSubject, userBody);

            return ResponseEntity.ok(
                    Map.of("message", "Application submitted successfully! A confirmation email has been sent."));
        } catch (Exception e) {
            return ResponseEntity.internalServerError()
                    .body(Map.of("error", "Failed to process application. Please try again later."));
        }
    }
}
