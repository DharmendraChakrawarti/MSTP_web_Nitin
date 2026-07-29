package com.maatrshri.backend.controller;

import com.maatrshri.backend.entity.*;
import com.maatrshri.backend.repository.*;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;
import java.util.Optional;

/**
 * Content CRUD controller — replaces contentRoutes.js.
 *
 * Public CRUD (GET public, write protected): careers, services, portfolios, testimonials, team
 * Private CRUD (GET protected, POST public): contacts, applications
 * Singleton: settings
 */
@RestController
@RequestMapping("/api")
public class ContentController {

    private final CareerRepository careerRepo;
    private final ServiceRepository serviceRepo;
    private final PortfolioRepository portfolioRepo;
    private final TestimonialRepository testimonialRepo;
    private final TeamMemberRepository teamMemberRepo;
    private final ContactRepository contactRepo;
    private final ApplicationRepository applicationRepo;
    private final SiteSettingsRepository siteSettingsRepo;

    public ContentController(CareerRepository careerRepo, ServiceRepository serviceRepo,
                             PortfolioRepository portfolioRepo, TestimonialRepository testimonialRepo,
                             TeamMemberRepository teamMemberRepo, ContactRepository contactRepo,
                             ApplicationRepository applicationRepo, SiteSettingsRepository siteSettingsRepo) {
        this.careerRepo = careerRepo;
        this.serviceRepo = serviceRepo;
        this.portfolioRepo = portfolioRepo;
        this.testimonialRepo = testimonialRepo;
        this.teamMemberRepo = teamMemberRepo;
        this.contactRepo = contactRepo;
        this.applicationRepo = applicationRepo;
        this.siteSettingsRepo = siteSettingsRepo;
    }

    // ==========================================
    // CAREERS (Public CRUD)
    // ==========================================

    @GetMapping("/careers")
    public ResponseEntity<List<Career>> getAllCareers() {
        return ResponseEntity.ok(careerRepo.findAllByOrderByCreatedAtDesc());
    }

    @GetMapping("/careers/{id}")
    public ResponseEntity<?> getCareer(@PathVariable Long id) {
        return careerRepo.findById(id)
                .<ResponseEntity<?>>map(ResponseEntity::ok)
                .orElse(ResponseEntity.status(HttpStatus.NOT_FOUND).body(Map.of("error", "Not found")));
    }

    @PostMapping("/careers")
    public ResponseEntity<Career> createCareer(@RequestBody Career career) {
        return ResponseEntity.status(HttpStatus.CREATED).body(careerRepo.save(career));
    }

    @PutMapping("/careers/{id}")
    public ResponseEntity<?> updateCareer(@PathVariable Long id, @RequestBody Career career) {
        return careerRepo.findById(id)
                .<ResponseEntity<?>>map(existing -> {
                    career.setId(id);
                    career.setCreatedAt(existing.getCreatedAt());
                    return ResponseEntity.ok(careerRepo.save(career));
                })
                .orElse(ResponseEntity.status(HttpStatus.NOT_FOUND).body(Map.of("error", "Not found")));
    }

    @DeleteMapping("/careers/{id}")
    public ResponseEntity<?> deleteCareer(@PathVariable Long id) {
        careerRepo.deleteById(id);
        return ResponseEntity.ok(Map.of("message", "Deleted successfully"));
    }

    // ==========================================
    // SERVICES (Public CRUD)
    // ==========================================

    @GetMapping("/services")
    public ResponseEntity<List<ServiceEntity>> getAllServices() {
        return ResponseEntity.ok(serviceRepo.findAllByOrderByCreatedAtDesc());
    }

    @GetMapping("/services/{id}")
    public ResponseEntity<?> getService(@PathVariable Long id) {
        return serviceRepo.findById(id)
                .<ResponseEntity<?>>map(ResponseEntity::ok)
                .orElse(ResponseEntity.status(HttpStatus.NOT_FOUND).body(Map.of("error", "Not found")));
    }

    @PostMapping("/services")
    public ResponseEntity<ServiceEntity> createService(@RequestBody ServiceEntity service) {
        return ResponseEntity.status(HttpStatus.CREATED).body(serviceRepo.save(service));
    }

    @PutMapping("/services/{id}")
    public ResponseEntity<?> updateService(@PathVariable Long id, @RequestBody ServiceEntity service) {
        return serviceRepo.findById(id)
                .<ResponseEntity<?>>map(existing -> {
                    service.setId(id);
                    service.setCreatedAt(existing.getCreatedAt());
                    return ResponseEntity.ok(serviceRepo.save(service));
                })
                .orElse(ResponseEntity.status(HttpStatus.NOT_FOUND).body(Map.of("error", "Not found")));
    }

    @DeleteMapping("/services/{id}")
    public ResponseEntity<?> deleteService(@PathVariable Long id) {
        serviceRepo.deleteById(id);
        return ResponseEntity.ok(Map.of("message", "Deleted successfully"));
    }

    // ==========================================
    // PORTFOLIOS (Public CRUD)
    // ==========================================

    @GetMapping("/portfolios")
    public ResponseEntity<List<Portfolio>> getAllPortfolios() {
        return ResponseEntity.ok(portfolioRepo.findAllByOrderByCreatedAtDesc());
    }

    @GetMapping("/portfolios/{id}")
    public ResponseEntity<?> getPortfolio(@PathVariable Long id) {
        return portfolioRepo.findById(id)
                .<ResponseEntity<?>>map(ResponseEntity::ok)
                .orElse(ResponseEntity.status(HttpStatus.NOT_FOUND).body(Map.of("error", "Not found")));
    }

    @PostMapping("/portfolios")
    public ResponseEntity<Portfolio> createPortfolio(@RequestBody Portfolio portfolio) {
        return ResponseEntity.status(HttpStatus.CREATED).body(portfolioRepo.save(portfolio));
    }

    @PutMapping("/portfolios/{id}")
    public ResponseEntity<?> updatePortfolio(@PathVariable Long id, @RequestBody Portfolio portfolio) {
        return portfolioRepo.findById(id)
                .<ResponseEntity<?>>map(existing -> {
                    portfolio.setId(id);
                    portfolio.setCreatedAt(existing.getCreatedAt());
                    return ResponseEntity.ok(portfolioRepo.save(portfolio));
                })
                .orElse(ResponseEntity.status(HttpStatus.NOT_FOUND).body(Map.of("error", "Not found")));
    }

    @DeleteMapping("/portfolios/{id}")
    public ResponseEntity<?> deletePortfolio(@PathVariable Long id) {
        portfolioRepo.deleteById(id);
        return ResponseEntity.ok(Map.of("message", "Deleted successfully"));
    }

    // ==========================================
    // TESTIMONIALS (Public CRUD)
    // ==========================================

    @GetMapping("/testimonials")
    public ResponseEntity<List<Testimonial>> getAllTestimonials() {
        return ResponseEntity.ok(testimonialRepo.findAllByOrderByCreatedAtDesc());
    }

    @GetMapping("/testimonials/{id}")
    public ResponseEntity<?> getTestimonial(@PathVariable Long id) {
        return testimonialRepo.findById(id)
                .<ResponseEntity<?>>map(ResponseEntity::ok)
                .orElse(ResponseEntity.status(HttpStatus.NOT_FOUND).body(Map.of("error", "Not found")));
    }

    @PostMapping("/testimonials")
    public ResponseEntity<Testimonial> createTestimonial(@RequestBody Testimonial testimonial) {
        return ResponseEntity.status(HttpStatus.CREATED).body(testimonialRepo.save(testimonial));
    }

    @PutMapping("/testimonials/{id}")
    public ResponseEntity<?> updateTestimonial(@PathVariable Long id, @RequestBody Testimonial testimonial) {
        return testimonialRepo.findById(id)
                .<ResponseEntity<?>>map(existing -> {
                    testimonial.setId(id);
                    testimonial.setCreatedAt(existing.getCreatedAt());
                    return ResponseEntity.ok(testimonialRepo.save(testimonial));
                })
                .orElse(ResponseEntity.status(HttpStatus.NOT_FOUND).body(Map.of("error", "Not found")));
    }

    @DeleteMapping("/testimonials/{id}")
    public ResponseEntity<?> deleteTestimonial(@PathVariable Long id) {
        testimonialRepo.deleteById(id);
        return ResponseEntity.ok(Map.of("message", "Deleted successfully"));
    }

    // ==========================================
    // TEAM MEMBERS (Public CRUD)
    // ==========================================

    @GetMapping("/team")
    public ResponseEntity<List<TeamMember>> getAllTeamMembers() {
        return ResponseEntity.ok(teamMemberRepo.findAllByOrderByCreatedAtDesc());
    }

    @GetMapping("/team/{id}")
    public ResponseEntity<?> getTeamMember(@PathVariable Long id) {
        return teamMemberRepo.findById(id)
                .<ResponseEntity<?>>map(ResponseEntity::ok)
                .orElse(ResponseEntity.status(HttpStatus.NOT_FOUND).body(Map.of("error", "Not found")));
    }

    @PostMapping("/team")
    public ResponseEntity<TeamMember> createTeamMember(@RequestBody TeamMember teamMember) {
        return ResponseEntity.status(HttpStatus.CREATED).body(teamMemberRepo.save(teamMember));
    }

    @PutMapping("/team/{id}")
    public ResponseEntity<?> updateTeamMember(@PathVariable Long id, @RequestBody TeamMember teamMember) {
        return teamMemberRepo.findById(id)
                .<ResponseEntity<?>>map(existing -> {
                    teamMember.setId(id);
                    teamMember.setCreatedAt(existing.getCreatedAt());
                    return ResponseEntity.ok(teamMemberRepo.save(teamMember));
                })
                .orElse(ResponseEntity.status(HttpStatus.NOT_FOUND).body(Map.of("error", "Not found")));
    }

    @DeleteMapping("/team/{id}")
    public ResponseEntity<?> deleteTeamMember(@PathVariable Long id) {
        teamMemberRepo.deleteById(id);
        return ResponseEntity.ok(Map.of("message", "Deleted successfully"));
    }

    // ==========================================
    // CONTACTS (Private CRUD — POST public)
    // ==========================================

    @GetMapping("/contacts")
    public ResponseEntity<List<Contact>> getAllContacts() {
        return ResponseEntity.ok(contactRepo.findAllByOrderByCreatedAtDesc());
    }

    @GetMapping("/contacts/{id}")
    public ResponseEntity<?> getContact(@PathVariable Long id) {
        return contactRepo.findById(id)
                .<ResponseEntity<?>>map(ResponseEntity::ok)
                .orElse(ResponseEntity.status(HttpStatus.NOT_FOUND).body(Map.of("error", "Not found")));
    }

    @PostMapping("/contacts")
    public ResponseEntity<Contact> createContact(@RequestBody Contact contact) {
        return ResponseEntity.status(HttpStatus.CREATED).body(contactRepo.save(contact));
    }

    @PutMapping("/contacts/{id}")
    public ResponseEntity<?> updateContact(@PathVariable Long id, @RequestBody Contact contact) {
        return contactRepo.findById(id)
                .<ResponseEntity<?>>map(existing -> {
                    contact.setId(id);
                    contact.setCreatedAt(existing.getCreatedAt());
                    return ResponseEntity.ok(contactRepo.save(contact));
                })
                .orElse(ResponseEntity.status(HttpStatus.NOT_FOUND).body(Map.of("error", "Not found")));
    }

    @DeleteMapping("/contacts/{id}")
    public ResponseEntity<?> deleteContact(@PathVariable Long id) {
        contactRepo.deleteById(id);
        return ResponseEntity.ok(Map.of("message", "Deleted successfully"));
    }

    // ==========================================
    // APPLICATIONS (Private CRUD — POST public)
    // ==========================================

    @GetMapping("/applications")
    public ResponseEntity<List<Application>> getAllApplications() {
        return ResponseEntity.ok(applicationRepo.findAllByOrderByCreatedAtDesc());
    }

    @GetMapping("/applications/{id}")
    public ResponseEntity<?> getApplication(@PathVariable Long id) {
        return applicationRepo.findById(id)
                .<ResponseEntity<?>>map(ResponseEntity::ok)
                .orElse(ResponseEntity.status(HttpStatus.NOT_FOUND).body(Map.of("error", "Not found")));
    }

    @PostMapping("/applications")
    public ResponseEntity<Application> createApplication(@RequestBody Application application) {
        return ResponseEntity.status(HttpStatus.CREATED).body(applicationRepo.save(application));
    }

    @PutMapping("/applications/{id}")
    public ResponseEntity<?> updateApplication(@PathVariable Long id, @RequestBody Application application) {
        return applicationRepo.findById(id)
                .<ResponseEntity<?>>map(existing -> {
                    application.setId(id);
                    application.setCreatedAt(existing.getCreatedAt());
                    return ResponseEntity.ok(applicationRepo.save(application));
                })
                .orElse(ResponseEntity.status(HttpStatus.NOT_FOUND).body(Map.of("error", "Not found")));
    }

    @DeleteMapping("/applications/{id}")
    public ResponseEntity<?> deleteApplication(@PathVariable Long id) {
        applicationRepo.deleteById(id);
        return ResponseEntity.ok(Map.of("message", "Deleted successfully"));
    }

    // ==========================================
    // SITE SETTINGS (Singleton)
    // ==========================================

    @GetMapping("/settings")
    public ResponseEntity<?> getSettings() {
        Optional<SiteSettings> settings = siteSettingsRepo.findSingleton();
        return ResponseEntity.ok(settings.orElse(new SiteSettings()));
    }

    @PostMapping("/settings")
    public ResponseEntity<?> saveSettings(@RequestBody SiteSettings incoming) {
        Optional<SiteSettings> existing = siteSettingsRepo.findSingleton();
        if (existing.isPresent()) {
            incoming.setId(existing.get().getId());
            incoming.setCreatedAt(existing.get().getCreatedAt());
        }
        return ResponseEntity.ok(siteSettingsRepo.save(incoming));
    }
}
