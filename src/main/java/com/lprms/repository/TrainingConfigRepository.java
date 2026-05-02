package com.lprms.repository;

import com.lprms.entity.TrainingConfig;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TrainingConfigRepository extends JpaRepository<TrainingConfig, Long> {
    List<TrainingConfig> findByMoHinhId(Long modelId);
}
