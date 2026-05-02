package com.lprms.service;

import com.lprms.entity.Dataset;
import com.lprms.repository.DatasetRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class DatasetService {
    
    private final DatasetRepository datasetRepository;
    
    public List<Dataset> getAllDatasets() {
        return datasetRepository.findAll();
    }
    
    public Optional<Dataset> getDatasetById(Long id) {
        return datasetRepository.findById(id);
    }
    
    public Dataset createDataset(Dataset dataset) {
        return datasetRepository.save(dataset);
    }
    
    public Dataset updateDataset(Long id, Dataset datasetDetails) {
        return datasetRepository.findById(id).map(dataset -> {
            dataset.setBienSo(datasetDetails.getBienSo());
            dataset.setMoTa(datasetDetails.getMoTa());
            dataset.setImageFile(datasetDetails.getImageFile());
            return datasetRepository.save(dataset);
        }).orElseThrow(() -> new RuntimeException("Dataset not found with id: " + id));
    }
    
    public void deleteDataset(Long id) {
        datasetRepository.deleteById(id);
    }
}
