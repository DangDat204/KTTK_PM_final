package com.lprms.controller;

import com.lprms.entity.Dataset;
import com.lprms.service.DatasetService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/datasets")
@RequiredArgsConstructor
public class DatasetController {
    
    private final DatasetService datasetService;
    
    @GetMapping
    public ResponseEntity<List<Dataset>> getAllDatasets() {
        return ResponseEntity.ok(datasetService.getAllDatasets());
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<Dataset> getDatasetById(@PathVariable Long id) {
        return datasetService.getDatasetById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }
    
    @PostMapping
    public ResponseEntity<Dataset> createDataset(@RequestBody Dataset dataset) {
        Dataset createdDataset = datasetService.createDataset(dataset);
        return ResponseEntity.status(HttpStatus.CREATED).body(createdDataset);
    }
    
    @PutMapping("/{id}")
    public ResponseEntity<Dataset> updateDataset(@PathVariable Long id, @RequestBody Dataset datasetDetails) {
        Dataset updatedDataset = datasetService.updateDataset(id, datasetDetails);
        return ResponseEntity.ok(updatedDataset);
    }
    
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteDataset(@PathVariable Long id) {
        datasetService.deleteDataset(id);
        return ResponseEntity.noContent().build();
    }
}
