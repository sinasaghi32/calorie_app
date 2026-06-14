package com.nutrilens.api.dto;
import com.nutrilens.api.model.Enums.*;import java.time.*;import java.util.*;
public class ApiDtos {
 public record AuthRequest(String email,String password){} public record AuthResponse(String token,String email){}
 public record ProfileDto(String name,Integer age,String gender,Double heightCm,Double weightKg,Goal goal,ActivityLevel activityLevel,Integer dailyCalorieTarget,Integer proteinTarget,boolean budgetMode,boolean bodybuildingMode,boolean studentMode,String country){}
 public record FoodItemDto(Long id,String name,String brand,String source,String sourceFoodId,double caloriesPer100g,double proteinPer100g,double carbsPer100g,double fatPer100g,double sugarPer100g,double fiberPer100g,double sodiumPer100g,double potassiumPer100g,double calciumPer100g,double magnesiumPer100g,double ironPer100g,double zincPer100g,double vitaminAPer100g,double vitaminB1Per100g,double vitaminB2Per100g,double vitaminB3Per100g,double vitaminB6Per100g,double vitaminB12Per100g,double vitaminCPer100g,double vitaminDPer100g,double vitaminEPer100g,double vitaminKPer100g,double folatePer100g){}
 public record FoodLogRequest(Long foodItemId,String foodName,MealType mealType,Instant eatenAt,double portionGrams,ConfidenceLevel confidenceLevel,String imageUrl){}
 public record FoodLogDto(Long id,String foodName,MealType mealType,Instant eatenAt,double portionGrams,double calories,double proteinG,double carbsG,double fatG,double sugarG,double fiberG,double sodiumMg,double potassiumMg,ConfidenceLevel confidenceLevel,Double calorieMin,Double calorieMax,boolean hiddenOilWarning){}
 public record DailySummaryDto(double totalCalories,double totalProtein,double totalCarbs,double totalFat,double totalSugar,double totalFiber,double totalSodium,double totalPotassium,int nutritionScore,int timingScore,int confidenceScore,String mainProblem,String bestNextFood,String aiFeedback){}
 public record RecommendationDto(String title,String message,List<String> foodsToAvoid,Map<String,String> plan){}
 public record MockPrediction(String foodName,double portionGrams,double calorieMin,double calorieMax,ConfidenceLevel confidence,String note){}
 public record SavedMealDto(Long id,String name,String description,double totalCalories,double totalProtein,double totalCarbs,double totalFat,String nutrientsJson){}
}
