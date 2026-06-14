package com.nutrilens.api.repository;
import com.nutrilens.api.model.Recommendation;import org.springframework.data.jpa.repository.JpaRepository;import java.util.*;import java.time.*;
public interface RecommendationRepository extends JpaRepository<Recommendation,Long>{ default List<Recommendation> noop(){return List.of();} }
