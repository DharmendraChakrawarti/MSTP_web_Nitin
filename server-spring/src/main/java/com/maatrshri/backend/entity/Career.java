package com.maatrshri.backend.entity;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDateTime;

@Entity
@Table(name = "careers")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class Career {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /** Unique job identifier visible to users (e.g., "100", "101") */
    @Column(name = "job_id")
    private String jobId;

    @Column(nullable = false)
    private String title;

    @Column(nullable = false)
    private String department;

    /** Full-time, Internship, etc. */
    @Column(nullable = false)
    private String type;

    @Column(nullable = false)
    private String experience;

    @Column(nullable = false)
    private String location;

    @Column(nullable = false)
    private String date;

    @Column(nullable = false, columnDefinition = "TEXT")
    private String description;

    private String primarySkills;

    private String secondarySkills;

    @Column(columnDefinition = "TEXT")
    private String overview;

    @Column(columnDefinition = "TEXT")
    private String eligibility;

    @Column(nullable = false)
    @Builder.Default
    private String status = "Published";

    @CreationTimestamp
    private LocalDateTime createdAt;

    @UpdateTimestamp
    private LocalDateTime updatedAt;
}
