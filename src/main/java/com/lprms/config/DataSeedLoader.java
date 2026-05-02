package com.lprms.config;

import com.lprms.entity.*;
import com.lprms.entity.enums.ModelStatus;
import com.lprms.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.time.LocalDate;

@Component
@RequiredArgsConstructor
public class DataSeedLoader implements CommandLineRunner {

    private final DatasetRepository datasetRepository;
    private final ModelRepository modelRepository;
    private final ViolationTypeRepository violationTypeRepository;
    private final RecognitionResultRepository recognitionResultRepository;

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

        // Check if violation types already exist
        if (violationTypeRepository.count() == 0) {
            createSampleViolationTypes();
        }

        // Check if recognition results already exist
        if (recognitionResultRepository.count() == 0) {
            createSampleRecognitionResults();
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

    private void createSampleViolationTypes() {
        // Violation Type 1
        ViolationType vt1 = new ViolationType();
        vt1.setTenLoai("Lắn vạch");
        vt1.setMucPhat(1000000L); // 1 triệu
        violationTypeRepository.save(vt1);

        // Violation Type 2
        ViolationType vt2 = new ViolationType();
        vt2.setTenLoai("Vượt đèn đỏ");
        vt2.setMucPhat(2000000L); // 2 triệu
        violationTypeRepository.save(vt2);

        // Violation Type 3
        ViolationType vt3 = new ViolationType();
        vt3.setTenLoai("Chạy quá tốc độ");
        vt3.setMucPhat(1500000L); // 1.5 triệu
        violationTypeRepository.save(vt3);

        // Violation Type 4
        ViolationType vt4 = new ViolationType();
        vt4.setTenLoai("Đỗ xe sai quy định");
        vt4.setMucPhat(500000L); // 500k
        violationTypeRepository.save(vt4);

        System.out.println("✅ Sample violation types created successfully!");
    }

    private void createSampleRecognitionResults() {
        // Get violation types
        ViolationType vt1 = violationTypeRepository.findAll().get(0);
        ViolationType vt2 = violationTypeRepository.findAll().get(1);
        ViolationType vt3 = violationTypeRepository.findAll().get(2);

        // Recognition Result 1 - 29-CD with violation
        RecognitionResult rr1 = new RecognitionResult();
        rr1.setLicensePlate("29-CD");
        rr1.setRecognitionDate(LocalDate.of(2025, 5, 15));
        rr1.setStatus("detected");
        rr1.setImageUrl("/images/recognition/29cd_001.jpg");
        rr1.setViolationType(vt1);
        rr1.setVerificationStatus("verified");
        rr1.setPenaltyAmount(1000000L);
        rr1.setNotes("Phát hiện vi phạm tại giao lộ Hai Bà Trưng - Hàng Bài");
        recognitionResultRepository.save(rr1);

        // Recognition Result 2 - 29-CD with violation
        RecognitionResult rr2 = new RecognitionResult();
        rr2.setLicensePlate("29-CD");
        rr2.setRecognitionDate(LocalDate.of(2025, 6, 2));
        rr2.setStatus("detected");
        rr2.setImageUrl("/images/recognition/29cd_002.jpg");
        rr2.setViolationType(vt2);
        rr2.setVerificationStatus("unverified");
        rr2.setPenaltyAmount(2000000L);
        rr2.setNotes("Phát hiện vi phạm tại Ngã Tư Sở");
        recognitionResultRepository.save(rr2);

        // Recognition Result 3 - 30-AB with violation
        RecognitionResult rr3 = new RecognitionResult();
        rr3.setLicensePlate("30-AB");
        rr3.setRecognitionDate(LocalDate.of(2025, 5, 20));
        rr3.setStatus("detected");
        rr3.setImageUrl("/images/recognition/30ab_001.jpg");
        rr3.setViolationType(vt3);
        rr3.setVerificationStatus("verified");
        rr3.setPenaltyAmount(1500000L);
        rr3.setNotes("Phát hiện vi phạm tại Đình Thôn");
        recognitionResultRepository.save(rr3);

        // Recognition Result 4 - 30-AB with violation
        RecognitionResult rr4 = new RecognitionResult();
        rr4.setLicensePlate("30-AB");
        rr4.setRecognitionDate(LocalDate.of(2025, 5, 25));
        rr4.setStatus("detected");
        rr4.setImageUrl("/images/recognition/30ab_002.jpg");
        rr4.setViolationType(vt1);
        rr4.setVerificationStatus("verified");
        rr4.setPenaltyAmount(1000000L);
        rr4.setNotes("Phát hiện vi phạm tại Phố Huế");
        recognitionResultRepository.save(rr4);

        // Recognition Result 5 - 36-EF clean
        RecognitionResult rr5 = new RecognitionResult();
        rr5.setLicensePlate("36-EF");
        rr5.setRecognitionDate(LocalDate.of(2025, 5, 18));
        rr5.setStatus("clean");
        rr5.setImageUrl("/images/recognition/36ef_001.jpg");
        rr5.setViolationType(null);
        rr5.setVerificationStatus(null);
        rr5.setPenaltyAmount(null);
        rr5.setNotes("Không phát hiện vi phạm");
        recognitionResultRepository.save(rr5);

        // Recognition Result 6 - 51-GH with violation
        RecognitionResult rr6 = new RecognitionResult();
        rr6.setLicensePlate("51-GH");
        rr6.setRecognitionDate(LocalDate.of(2025, 6, 5));
        rr6.setStatus("detected");
        rr6.setImageUrl("/images/recognition/51gh_001.jpg");
        rr6.setViolationType(vt2);
        rr6.setVerificationStatus("verified");
        rr6.setPenaltyAmount(2000000L);
        rr6.setNotes("Phát hiện vi phạm tại Q1, TPHCM");
        recognitionResultRepository.save(rr6);

        System.out.println("✅ Sample recognition results created successfully!");
    }
}
