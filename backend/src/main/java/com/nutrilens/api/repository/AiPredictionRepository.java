package com.nutrilens.api.repository;
import com.nutrilens.api.model.AiPrediction;import org.springframework.data.jpa.repository.JpaRepository;import java.util.*;import java.time.*;
public interface AiPredictionRepository extends JpaRepository<AiPrediction,Long>{ default List<AiPrediction> noop(){return List.of();} }
