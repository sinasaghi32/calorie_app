package com.nutrilens.api.model;
import jakarta.persistence.*;import lombok.Data;import java.time.*;
@Entity @Data public class DailySummary{ @Id @GeneratedValue(strategy=GenerationType.IDENTITY) Long id; @ManyToOne(optional=false) AppUser user; LocalDate date; double totalCalories,totalProtein,totalCarbs,totalFat,totalSugar,totalFiber,totalSodium,totalPotassium; int nutritionScore,timingScore,confidenceScore; String mainProblem,bestNextFood; @Column(length=2000) String aiFeedback; }
