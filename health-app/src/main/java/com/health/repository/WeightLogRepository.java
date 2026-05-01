package com.health.repository;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import com.health.model.WeightLog;

public interface WeightLogRepository
        extends JpaRepository<WeightLog, Long> {

    List<WeightLog> findByUserId(Long userId);
}