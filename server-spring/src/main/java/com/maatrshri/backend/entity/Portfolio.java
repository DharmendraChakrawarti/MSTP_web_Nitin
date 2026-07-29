package com.maatrshri.backend.entity;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

@Entity
@Table(name = "portfolios")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class Portfolio {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /** Unique portfolio slug (e.g., "ekatr", "consta") */
    @Column(name = "portfolio_id", nullable = false, unique = true)
    private String portfolioId;

    @Column(nullable = false)
    private String title;

    @Column(columnDefinition = "TEXT")
    private String image;

    private String caseStudyTitle;

    @Column(columnDefinition = "TEXT")
    private String description;

    @Column(columnDefinition = "TEXT")
    private String challengeDescription;

    /** Stored as JSON array: [{"title": "..."}, ...] */
    @JdbcTypeCode(SqlTypes.JSON)
    @Column(columnDefinition = "TEXT")
    private List<Map<String, String>> challenges;

    /** Stored as JSON array: [{"name": "...", "icon": "..."}, ...] */
    @JdbcTypeCode(SqlTypes.JSON)
    @Column(columnDefinition = "TEXT")
    private List<Map<String, String>> tools;

    /** Stored as JSON object: {"text": "...", "author": "...", "role": "...", "avatar": "..."} */
    @JdbcTypeCode(SqlTypes.JSON)
    @Column(columnDefinition = "TEXT")
    private Map<String, String> testimonial;

    @CreationTimestamp
    private LocalDateTime createdAt;

    @UpdateTimestamp
    private LocalDateTime updatedAt;
}
