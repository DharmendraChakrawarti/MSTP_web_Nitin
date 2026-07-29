package com.maatrshri.backend.entity;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDateTime;

@Entity
@Table(name = "applications")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class Application {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String jobTitle;

    private String jobId;

    private String firstName;

    private String lastName;

    private String email;

    private String countryCode;

    private String phone;

    private String country;

    private String city;

    private String resumeName;

    @Column(columnDefinition = "TEXT")
    private String coverLetter;

    private String githubUrl;

    private String linkedinUrl;

    @Column(nullable = false)
    @Builder.Default
    private String status = "Pending";

    @Builder.Default
    private LocalDateTime appliedAt = LocalDateTime.now();

    @CreationTimestamp
    private LocalDateTime createdAt;

    @UpdateTimestamp
    private LocalDateTime updatedAt;
}
