package com.nutrilens.api.model;
import jakarta.persistence.*;import lombok.Data;import java.time.*;
@Entity @Data public class SavedMeal{ @Id @GeneratedValue(strategy=GenerationType.IDENTITY) Long id; @ManyToOne(optional=false) AppUser user; String name; String description; double totalCalories,totalProtein,totalCarbs,totalFat; @Column(length=4000) String nutrientsJson; }
