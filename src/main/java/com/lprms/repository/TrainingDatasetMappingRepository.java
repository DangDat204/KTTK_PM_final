package com.lprms.repository;

import com.lprms.entity.TrainingDatasetMapping;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TrainingDatasetMappingRepository extends JpaRepository<TrainingDatasetMapping, Long> {
    List<TrainingDatasetMapping> findByTrainingConfigId(Long trainingConfigId);
}
