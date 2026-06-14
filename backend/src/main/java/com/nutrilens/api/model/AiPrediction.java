package com.nutrilens.api.model;
import jakarta.persistence.*;import lombok.Data;import java.time.*;
@Entity @Data public class AiPrediction{ @Id @GeneratedValue(strategy=GenerationType.IDENTITY) Long id; @ManyToOne(optional=false) AppUser user; String imageUrl; @Column(length=4000) String predictedFoodsJson; String confidence; double calorieMin,calorieMax; boolean userCorrected; Instant createdAt=Instant.now(); }
