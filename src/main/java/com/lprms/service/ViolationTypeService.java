package com.lprms.service;

import com.lprms.entity.ViolationType;
import com.lprms.repository.ViolationTypeRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class ViolationTypeService {
    
    private final ViolationTypeRepository violationTypeRepository;
    
    public List<ViolationType> getAllViolationTypes() {
        return violationTypeRepository.findAll();
    }
    
    public Optional<ViolationType> getViolationTypeById(Long id) {
        return violationTypeRepository.findById(id);
    }
    
    public ViolationType createViolationType(ViolationType violationType) {
        return violationTypeRepository.save(violationType);
    }
    
    public ViolationType updateViolationType(Long id, ViolationType violationTypeDetails) {
        return violationTypeRepository.findById(id).map(violationType -> {
            violationType.setTenLoai(violationTypeDetails.getTenLoai());
            violationType.setMucPhat(violationTypeDetails.getMucPhat());
            violationType.setMoTa(violationTypeDetails.getMoTa());
            return violationTypeRepository.save(violationType);
        }).orElseThrow(() -> new RuntimeException("ViolationType not found with id: " + id));
    }
    
    public void deleteViolationType(Long id) {
        violationTypeRepository.deleteById(id);
    }
}
