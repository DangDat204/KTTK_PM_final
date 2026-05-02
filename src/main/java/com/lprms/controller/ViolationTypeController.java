package com.lprms.controller;

import com.lprms.entity.ViolationType;
import com.lprms.service.ViolationTypeService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/violation-types")
@RequiredArgsConstructor
public class ViolationTypeController {
    
    private final ViolationTypeService violationTypeService;
    
    @GetMapping
    public ResponseEntity<List<ViolationType>> getAllViolationTypes() {
        return ResponseEntity.ok(violationTypeService.getAllViolationTypes());
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<ViolationType> getViolationTypeById(@PathVariable Long id) {
        return violationTypeService.getViolationTypeById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }
    
    @PostMapping
    public ResponseEntity<ViolationType> createViolationType(@RequestBody ViolationType violationType) {
        ViolationType createdType = violationTypeService.createViolationType(violationType);
        return ResponseEntity.status(HttpStatus.CREATED).body(createdType);
    }
    
    @PutMapping("/{id}")
    public ResponseEntity<ViolationType> updateViolationType(
            @PathVariable Long id,
            @RequestBody ViolationType violationTypeDetails) {
        ViolationType updatedType = violationTypeService.updateViolationType(id, violationTypeDetails);
        return ResponseEntity.ok(updatedType);
    }
    
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteViolationType(@PathVariable Long id) {
        violationTypeService.deleteViolationType(id);
        return ResponseEntity.noContent().build();
    }
}
