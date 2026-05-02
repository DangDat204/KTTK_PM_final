package com.lprms.service;

import com.lprms.entity.Model;
import com.lprms.repository.ModelRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class ModelService {
    
    private final ModelRepository modelRepository;
    
    public List<Model> getAllModels() {
        return modelRepository.findAll();
    }
    
    public Optional<Model> getModelById(Long id) {
        return modelRepository.findById(id);
    }
    
    public Model createModel(Model model) {
        return modelRepository.save(model);
    }
    
    public Model updateModel(Long id, Model modelDetails) {
        return modelRepository.findById(id).map(model -> {
            model.setTenMoHinh(modelDetails.getTenMoHinh());
            model.setKienTruc(modelDetails.getKienTruc());
            model.setPhienBan(modelDetails.getPhienBan());
            return modelRepository.save(model);
        }).orElseThrow(() -> new RuntimeException("Model not found with id: " + id));
    }
    
    public void deleteModel(Long id) {
        modelRepository.deleteById(id);
    }
}
