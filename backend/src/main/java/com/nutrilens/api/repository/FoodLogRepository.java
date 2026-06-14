package com.nutrilens.api.repository;
import com.nutrilens.api.model.*;import org.springframework.data.jpa.repository.JpaRepository;import java.time.*;import java.util.*;
public interface FoodLogRepository extends JpaRepository<FoodLog,Long>{List<FoodLog> findByUserAndEatenAtBetweenOrderByEatenAt(AppUser u, Instant start, Instant end);}
