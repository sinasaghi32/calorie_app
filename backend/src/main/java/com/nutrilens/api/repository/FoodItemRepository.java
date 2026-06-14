package com.nutrilens.api.repository;
import com.nutrilens.api.model.FoodItem;import org.springframework.data.jpa.repository.JpaRepository;import java.util.*;
public interface FoodItemRepository extends JpaRepository<FoodItem,Long>{List<FoodItem> findTop20ByNameContainingIgnoreCase(String q); Optional<FoodItem> findBySourceFoodId(String sourceFoodId);}
