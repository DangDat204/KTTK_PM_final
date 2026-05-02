package com.lprms.controller;

import com.lprms.entity.Model;
import com.lprms.entity.TrainingConfig;
import com.lprms.entity.TrainingResult;
import com.lprms.service.TrainingService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/training")
@RequiredArgsConstructor
public class TrainingController {
    
    private final TrainingService trainingService;
    
    /**
     * POST /training/start
     * Start mock training simulation
     */
    @PostMapping("/start")
    public ResponseEntity<TrainingResult> startTraining(@RequestBody Map<String, Object> request) {
        Long modelId = ((Number) request.get("modelId")).longValue();
        
        @SuppressWarnings("unchecked")
        List<Number> datasetIdsList = (List<Number>) request.get("datasetIds");
        List<Long> datasetIds = datasetIdsList.stream()
                .map(Number::longValue)
                .toList();
        
        Integer batchSize = request.get("batchSize") != null ? 
                ((Number) request.get("batchSize")).intValue() : 32;
        Integer epochs = request.get("epochs") != null ? 
                ((Number) request.get("epochs")).intValue() : 50;
        
        TrainingResult result = trainingService.startTraining(modelId, datasetIds, batchSize, epochs);
        return ResponseEntity.status(HttpStatus.CREATED).body(result);
    }
    
    /**
     * GET /training/history/{modelId}
     * Get training history for a model
     */
    @GetMapping("/history/{modelId}")
    public ResponseEntity<List<TrainingConfig>> getTrainingHistory(@PathVariable Long modelId) {
        List<TrainingConfig> history = trainingService.getTrainingHistory(modelId);
        return ResponseEntity.ok(history);
    }

    /**
     * GET /training/history-detailed/{modelId}
     * Get training history with detailed results for a model
     */
    @GetMapping("/history-detailed/{modelId}")
    public ResponseEntity<List<Map<String, Object>>> getTrainingHistoryDetailed(@PathVariable Long modelId) {
        List<Map<String, Object>> history = trainingService.getTrainingHistoryDetailed(modelId);
        return ResponseEntity.ok(history);
    }
    
    /**
     * POST /training/save/{trainingResultId}
     * Save model version after training
     */
    @PostMapping("/save/{trainingResultId}")
    public ResponseEntity<Map<String, Object>> saveModelVersion(@PathVariable Long trainingResultId) {
        Model updatedModel = trainingService.saveModelVersion(trainingResultId);
        
        Map<String, Object> response = new HashMap<>();
        response.put("message", "Model version saved successfully");
        response.put("model", updatedModel);
        response.put("newVersion", updatedModel.getPhienBan());
        
        return ResponseEntity.ok(response);
    }
}
