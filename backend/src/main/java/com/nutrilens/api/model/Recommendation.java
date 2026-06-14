package com.nutrilens.api.model;
import jakarta.persistence.*;import lombok.Data;import java.time.*;
@Entity @Data public class Recommendation{ @Id @GeneratedValue(strategy=GenerationType.IDENTITY) Long id; @ManyToOne(optional=false) AppUser user; LocalDate date; @Enumerated(EnumType.STRING) Enums.RecommendationType type; String title; @Column(length=3000) String message; Instant createdAt=Instant.now(); }
