package com.health.repository;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import com.health.model.WaterLog;

public interface WaterLogRepository
        extends JpaRepository<WaterLog,Long>{

    List<WaterLog> findByUserId(Long userId);
}