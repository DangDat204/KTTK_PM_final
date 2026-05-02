package com.lprms.controller;

import com.lprms.service.ViolationStatisticsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/violations")
@CrossOrigin(origins = "http://localhost:3000")
public class ViolationStatisticsController {

    @Autowired
    private ViolationStatisticsService violationStatisticsService;

    /**
     * Lấy thống kê tổng hợp vi phạm
     */
    @GetMapping("/statistics")
    public ResponseEntity<Map<String, Object>> getStatistics(
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate startDate,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate endDate) {
        return ResponseEntity.ok(violationStatisticsService.getStatistics(startDate, endDate));
    }

    /**
     * Lấy danh sách xe có vi phạm
     */
    @GetMapping("/vehicles")
    public ResponseEntity<List<Map<String, Object>>> getViolatingVehicles(
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate startDate,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate endDate) {
        return ResponseEntity.ok(violationStatisticsService.getViolatingVehicles(startDate, endDate));
    }

    /**
     * Lấy chi tiết vi phạm của một xe
     */
    @GetMapping("/vehicle-details")
    public ResponseEntity<Map<String, Object>> getViolationDetails(
            @RequestParam String licensePlate,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate startDate,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate endDate) {
        return ResponseEntity.ok(violationStatisticsService.getViolationDetails(licensePlate, startDate, endDate));
    }

    /**
     * Cập nhật trạng thái xác thực cho vi phạm
     */
    @PutMapping("/verify/{violationId}")
    public ResponseEntity<Map<String, Object>> verifyViolation(@PathVariable Integer violationId) {
        violationStatisticsService.verifyViolation(violationId);
        return ResponseEntity.ok(Map.of("message", "Xác thực vi phạm thành công"));
    }
}
