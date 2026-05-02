package com.lprms.service;

import com.lprms.entity.RecognitionResult;
import com.lprms.repository.RecognitionResultRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.*;
import java.util.stream.Collectors;

@Service
public class ViolationStatisticsService {

    @Autowired
    private RecognitionResultRepository recognitionResultRepository;

    /**
     * Lấy thống kê tổng hợp vi phạm trong khoảng thời gian
     */
    public Map<String, Object> getStatistics(LocalDate startDate, LocalDate endDate) {
        Long totalViolations = recognitionResultRepository.countViolationsBetween(startDate, endDate);
        Long verifiedViolations = recognitionResultRepository.countVerifiedViolationsBetween(startDate, endDate);
        Long unverifiedViolations = recognitionResultRepository.countUnverifiedViolationsBetween(startDate, endDate);

        Map<String, Object> result = new HashMap<>();
        result.put("totalViolations", totalViolations != null ? totalViolations : 0);
        result.put("verifiedViolations", verifiedViolations != null ? verifiedViolations : 0);
        result.put("unverifiedViolations", unverifiedViolations != null ? unverifiedViolations : 0);
        return result;
    }

    /**
     * Lấy danh sách xe có vi phạm trong khoảng thời gian
     */
    public List<Map<String, Object>> getViolatingVehicles(LocalDate startDate, LocalDate endDate) {
        List<String> licensePlates = recognitionResultRepository.findDistinctLicensePlatesBetween(startDate, endDate);
        
        List<Map<String, Object>> result = new ArrayList<>();
        int stt = 1;
        for (String licensePlate : licensePlates) {
            List<RecognitionResult> violations = recognitionResultRepository.findByLicensePlateAndDateRange(licensePlate, startDate, endDate);
            Map<String, Object> vehicle = new HashMap<>();
            vehicle.put("stt", stt++);
            vehicle.put("licensePlate", licensePlate);
            vehicle.put("violationCount", violations.size());
            result.add(vehicle);
        }

        return result;
    }

    /**
     * Lấy chi tiết vi phạm của một xe
     */
    public Map<String, Object> getViolationDetails(String licensePlate, LocalDate startDate, LocalDate endDate) {
        List<RecognitionResult> violations = recognitionResultRepository.findByLicensePlateAndDateRange(licensePlate, startDate, endDate);

        List<Map<String, Object>> violationDetails = new ArrayList<>();
        Long totalPenalty = 0L;
        int stt = 1;

        for (RecognitionResult result : violations) {
            Map<String, Object> detail = new HashMap<>();
            detail.put("stt", stt++);
            detail.put("violationType", result.getViolationType() != null ? result.getViolationType().getTenLoai() : "N/A");
            detail.put("penaltyAmount", result.getPenaltyAmount() != null ? result.getPenaltyAmount() : 0);
            detail.put("detectionDate", result.getRecognitionDate());
            detail.put("verificationStatus", result.getVerificationStatus() != null ? result.getVerificationStatus() : "unverified");
            detail.put("id", result.getId());
            violationDetails.add(detail);
            
            if (result.getPenaltyAmount() != null) {
                totalPenalty += result.getPenaltyAmount();
            }
        }

        Map<String, Object> response = new HashMap<>();
        response.put("licensePlate", licensePlate);
        response.put("violations", violationDetails);
        response.put("totalPenalty", totalPenalty);
        return response;
    }

    /**
     * Cập nhật trạng thái xác thực cho vi phạm
     */
    public RecognitionResult verifyViolation(Integer violationId) {
        RecognitionResult result = recognitionResultRepository.findById(violationId).orElse(null);
        if (result != null) {
            result.setVerificationStatus("verified");
            result = recognitionResultRepository.save(result);
        }
        return result;
    }
}
