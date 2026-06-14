package com.nutrilens.api.repository;
import com.nutrilens.api.model.DailySummary;import org.springframework.data.jpa.repository.JpaRepository;import java.util.*;import java.time.*;
public interface DailySummaryRepository extends JpaRepository<DailySummary,Long>{ default List<DailySummary> noop(){return List.of();} }
