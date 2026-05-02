package com.lprms.repository;

import com.lprms.entity.RecognitionResult;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface RecognitionResultRepository extends JpaRepository<RecognitionResult, Integer> {
    
    List<RecognitionResult> findByRecognitionDateBetween(LocalDate startDate, LocalDate endDate);
    
    List<RecognitionResult> findByLicensePlate(String licensePlate);
    
    @Query("SELECT DISTINCT r.licensePlate FROM RecognitionResult r WHERE r.recognitionDate BETWEEN :startDate AND :endDate AND r.status = 'detected'")
    List<String> findDistinctLicensePlatesBetween(@Param("startDate") LocalDate startDate, @Param("endDate") LocalDate endDate);
    
    @Query("SELECT r FROM RecognitionResult r WHERE r.licensePlate = :licensePlate AND r.recognitionDate BETWEEN :startDate AND :endDate AND r.status = 'detected'")
    List<RecognitionResult> findByLicensePlateAndDateRange(@Param("licensePlate") String licensePlate, 
                                                           @Param("startDate") LocalDate startDate, 
                                                           @Param("endDate") LocalDate endDate);

    @Query("SELECT COUNT(r) FROM RecognitionResult r WHERE r.recognitionDate BETWEEN :startDate AND :endDate AND r.status = 'detected'")
    Long countViolationsBetween(@Param("startDate") LocalDate startDate, @Param("endDate") LocalDate endDate);

    @Query("SELECT COUNT(r) FROM RecognitionResult r WHERE r.recognitionDate BETWEEN :startDate AND :endDate AND r.status = 'detected' AND r.verificationStatus = 'verified'")
    Long countVerifiedViolationsBetween(@Param("startDate") LocalDate startDate, @Param("endDate") LocalDate endDate);

    @Query("SELECT COUNT(r) FROM RecognitionResult r WHERE r.recognitionDate BETWEEN :startDate AND :endDate AND r.status = 'detected' AND r.verificationStatus = 'unverified'")
    Long countUnverifiedViolationsBetween(@Param("startDate") LocalDate startDate, @Param("endDate") LocalDate endDate);
}
