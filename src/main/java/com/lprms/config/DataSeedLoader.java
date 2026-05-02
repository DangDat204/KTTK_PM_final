package com.lprms.config;

import com.lprms.entity.Dataset;
import com.lprms.entity.Model;
import com.lprms.entity.enums.ModelStatus;
import com.lprms.repository.DatasetRepository;
import com.lprms.repository.ModelRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class DataSeedLoader implements CommandLineRunner {

    private final DatasetRepository datasetRepository;
    private final ModelRepository modelRepository;

    @Override
    public void run(String... args) throws Exception {
        // Check if datasets already exist
        if (datasetRepository.count() == 0) {
            createSampleDatasets();
        }
        
        // Check if models already exist
        if (modelRepository.count() == 0) {
            createSampleModels();
        }
    }

    private void createSampleDatasets() {
        // Dataset 1
        Dataset dataset1 = new Dataset();
        dataset1.setBienSo("29-AB-1234");
        dataset1.setMoTa("License plate sample 1 - Hanoi area");
        dataset1.setImageFile("/images/plates/hanoi_plate_001.jpg");
        datasetRepository.save(dataset1);

        // Dataset 2
        Dataset dataset2 = new Dataset();
        dataset2.setBienSo("30-CD-5678");
        dataset2.setMoTa("License plate sample 2 - Hanoi area");
        dataset2.setImageFile("/images/plates/hanoi_plate_002.jpg");
        datasetRepository.save(dataset2);

        // Dataset 3
        Dataset dataset3 = new Dataset();
        dataset3.setBienSo("36-EF-9012");
        dataset3.setMoTa("License plate sample 3 - HCM area");
        dataset3.setImageFile("/images/plates/hcm_plate_001.jpg");
        datasetRepository.save(dataset3);

        // Dataset 4
        Dataset dataset4 = new Dataset();
        dataset4.setBienSo("51-GH-3456");
        dataset4.setMoTa("License plate sample 4 - HCM area");
        dataset4.setImageFile("/images/plates/hcm_plate_002.jpg");
        datasetRepository.save(dataset4);

        // Dataset 5
        Dataset dataset5 = new Dataset();
        dataset5.setBienSo("37-IJ-7890");
        dataset5.setMoTa("License plate sample 5 - Binh Duong area");
        dataset5.setImageFile("/images/plates/binh_duong_plate_001.jpg");
        datasetRepository.save(dataset5);

        // Dataset 6
        Dataset dataset6 = new Dataset();
        dataset6.setBienSo("59-KL-2468");
        dataset6.setMoTa("License plate sample 6 - Long An area");
        dataset6.setImageFile("/images/plates/long_an_plate_001.jpg");
        datasetRepository.save(dataset6);

        // Dataset 7
        Dataset dataset7 = new Dataset();
        dataset7.setBienSo("29-MN-1357");
        dataset7.setMoTa("License plate sample 7 - Hanoi area");
        dataset7.setImageFile("/images/plates/hanoi_plate_003.jpg");
        datasetRepository.save(dataset7);

        // Dataset 8
        Dataset dataset8 = new Dataset();
        dataset8.setBienSo("30-OP-2469");
        dataset8.setMoTa("License plate sample 8 - Hanoi area");
        dataset8.setImageFile("/images/plates/hanoi_plate_004.jpg");
        datasetRepository.save(dataset8);

        // Dataset 9
        Dataset dataset9 = new Dataset();
        dataset9.setBienSo("51-QR-3579");
        dataset9.setMoTa("License plate sample 9 - HCM area");
        dataset9.setImageFile("/images/plates/hcm_plate_003.jpg");
        datasetRepository.save(dataset9);

        // Dataset 10
        Dataset dataset10 = new Dataset();
        dataset10.setBienSo("36-ST-4680");
        dataset10.setMoTa("License plate sample 10 - HCM area");
        dataset10.setImageFile("/images/plates/hcm_plate_004.jpg");
        datasetRepository.save(dataset10);

        System.out.println("✅ Sample datasets created successfully!");
    }
    
    private void createSampleModels() {
        // Model 1 - YOLOv8
        Model model1 = new Model();
        model1.setTenMoHinh("YOLOv8 License Plate Detector");
        model1.setKienTruc("YOLOv8 Deep Learning Architecture");
        model1.setPhienBan("V1.0");
        model1.setTrangThai(ModelStatus.NOT_TRAINED);
        model1.setDoChinhXac(0.0);
        modelRepository.save(model1);

        // Model 2 - ResNet50
        Model model2 = new Model();
        model2.setTenMoHinh("ResNet50 Plate Recognition");
        model2.setKienTruc("ResNet50 Architecture");
        model2.setPhienBan("V1.0");
        model2.setTrangThai(ModelStatus.NOT_TRAINED);
        model2.setDoChinhXac(0.0);
        modelRepository.save(model2);

        // Model 3 - CNN
        Model model3 = new Model();
        model3.setTenMoHinh("Custom CNN Model");
        model3.setKienTruc("Custom Convolutional Neural Network");
        model3.setPhienBan("V1.0");
        model3.setTrangThai(ModelStatus.NOT_TRAINED);
        model3.setDoChinhXac(0.0);
        modelRepository.save(model3);

        System.out.println("✅ Sample models created successfully!");
    }
}
