package com.lprms.repository;

import com.lprms.entity.TrainingResult;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TrainingResultRepository extends JpaRepository<TrainingResult, Long> {
}
