package com.nutrilens.api.model;
import jakarta.persistence.*;import lombok.Data;import java.time.*;
@Entity @Table(name="app_users") @Data public class AppUser{ @Id @GeneratedValue(strategy=GenerationType.IDENTITY) Long id; @Column(unique=true,nullable=false) String email; @Column(nullable=false) String passwordHash; Instant createdAt=Instant.now(); }
