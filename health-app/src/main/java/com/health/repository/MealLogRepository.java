package com.health.repository;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import com.health.model.MealLog;

public interface MealLogRepository extends JpaRepository<MealLog, Long> {
    List<MealLog> findByUserId(Long userId);
}