package com.nutrilens.api.repository;
import com.nutrilens.api.model.*;import org.springframework.data.jpa.repository.JpaRepository;import java.util.*;
public interface SavedMealRepository extends JpaRepository<SavedMeal,Long>{List<SavedMeal> findByUser(AppUser user);}
