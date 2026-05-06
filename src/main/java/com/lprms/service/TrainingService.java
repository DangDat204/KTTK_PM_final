package com.lprms.service;

import com.lprms.entity.*;
import com.lprms.entity.enums.ModelStatus;
import com.lprms.entity.enums.TrainingStatus;
import com.lprms.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
@RequiredArgsConstructor
public class TrainingService {
    
    private final TrainingConfigRepository trainingConfigRepository;
    private final TrainingResultRepository trainingResultRepository;
    private final ModelRepository modelRepository;
    private final DatasetRepository datasetRepository;
    private final TrainingDatasetMappingRepository mappingRepository;
    private final Random random = new Random();
    
    
    public TrainingResult startTraining(Long modelId, List<Long> datasetIds, Integer batchSize, Integer epochs) {
     
        Model model = modelRepository.findById(modelId)
                .orElseThrow(() -> new RuntimeException("Model not found"));
        
        TrainingConfig config = new TrainingConfig();
        config.setMoHinh(model);
        config.setSoLuongMau(datasetIds.size());
        config.setBatchSize(batchSize != null ? batchSize : 32);
        config.setEpochs(epochs != null ? epochs : 50);
        config.setEarlyStopping(true);
        config.setTrangThai(TrainingStatus.RUNNING);
        
        TrainingConfig savedConfig = trainingConfigRepository.save(config);
        
        for (Long datasetId : datasetIds) {
            Dataset dataset = datasetRepository.findById(datasetId)
                    .orElseThrow(() -> new RuntimeException("Dataset not found"));
            
            TrainingDatasetMapping mapping = new TrainingDatasetMapping();
            mapping.setTrainingConfig(savedConfig);
            mapping.setDataset(dataset);
            mappingRepository.save(mapping);
        }
        
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        
        
        Double accuracy = 80.0 + (random.nextDouble() * 18); // 80-98
        Double lossStart = 0.5 + (random.nextDouble() * 0.5); // 0.5-1.0
        Double lossEnd = 0.1 + (random.nextDouble() * 0.2); // 0.1-0.3
        Double precision = 85.0 + (random.nextDouble() * 14); // 85-99
        
        
        TrainingResult result = new TrainingResult();
        result.setTrainingConfig(savedConfig);
        result.setAccuracy(accuracy);
        result.setLossStart(lossStart);
        result.setLossEnd(lossEnd);
        result.setPrecision(precision);
        
        TrainingResult savedResult = trainingResultRepository.save(result);
        
        
        return savedResult;
    }
    
    
    public List<TrainingConfig> getTrainingHistory(Long modelId) {
        return trainingConfigRepository.findByMoHinhId(modelId);
    }
    
    /**
     * Save model version AND update model accuracy/status
     * This is called when user clicks "Save" button
     */
    public Model saveModelVersion(Long trainingResultId) {
        TrainingResult result = trainingResultRepository.findById(trainingResultId)
                .orElseThrow(() -> new RuntimeException("TrainingResult not found"));
        
        TrainingConfig config = result.getTrainingConfig();
        Model model = config.getMoHinh();
        
    
        model.setDoChinhXac(result.getAccuracy());
        model.setTrangThai(ModelStatus.TRAINED);
        
       
        String currentVersion = model.getPhienBan();
        String newVersion = incrementVersion(currentVersion);
        model.setPhienBan(newVersion);
        
        Model savedModel = modelRepository.save(model);
        
        config.setTrangThai(TrainingStatus.DONE);
        trainingConfigRepository.save(config);
        
        return savedModel;
    }
    
    /**
     * Get training history with detailed results for a model
     */
    public List<Map<String, Object>> getTrainingHistoryDetailed(Long modelId) {
        List<TrainingConfig> configs = trainingConfigRepository.findByMoHinhId(modelId);
        List<Map<String, Object>> result = new ArrayList<>();
        
        for (TrainingConfig config : configs) {
            Map<String, Object> item = new HashMap<>();
            item.put("id", config.getId());
            item.put("trangThai", config.getTrangThai());
            item.put("batchSize", config.getBatchSize());
            item.put("epochs", config.getEpochs());
            item.put("soLuongMau", config.getSoLuongMau());
            item.put("earlyStopping", config.getEarlyStopping());
            
            // Add TrainingResult details if available
            if (config.getTrainingResult() != null) {
                TrainingResult tr = config.getTrainingResult();
                item.put("accuracy", tr.getAccuracy());
                item.put("precision", tr.getPrecision());
                item.put("lossStart", tr.getLossStart());
                item.put("lossEnd", tr.getLossEnd());
                item.put("trainingTime", tr.getTime());
            } else {
                item.put("accuracy", null);
                item.put("precision", null);
                item.put("lossStart", null);
                item.put("lossEnd", null);
                item.put("trainingTime", null);
            }
            
            result.add(item);
        }
        
        return result;
    }
    
    /**
     * Helper: Increment version string
     */
    private String incrementVersion(String currentVersion) {
        try {
            String[] parts = currentVersion.split("\\.");
            int minor = Integer.parseInt(parts[1]);
            minor++;
            return parts[0] + "." + minor;
        } catch (Exception e) {
            return "1.0";
        }
    }
}
