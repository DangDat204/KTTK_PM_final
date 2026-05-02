package com.lprms.entity;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "tbl_kq_nhan_dang")
public class RecognitionResult {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name = "bien_so_xe", length = 20, nullable = false)
    private String licensePlate;

    @Column(name = "ngay_nhan_dang", nullable = false)
    private LocalDate recognitionDate;

    @Column(name = "trang_thai", length = 50)
    private String status; // "detected" - phát hiện vi phạm, "clean" - không vi phạm

    @Column(name = "hinh_anh", columnDefinition = "LONGTEXT")
    private String imageUrl;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_loai_vi_pham")
    private ViolationType violationType;

    @Column(name = "trang_thai_xac_thuc", length = 50)
    private String verificationStatus; // "verified" - đã xác thực, "unverified" - chưa xác thực

    @Column(name = "muc_phat")
    private Long penaltyAmount; // số tiền phạt (đơn vị: VND)

    @Column(name = "ghi_chu")
    private String notes;

    public RecognitionResult() {}

    public RecognitionResult(String licensePlate, LocalDate recognitionDate, String status, String imageUrl) {
        this.licensePlate = licensePlate;
        this.recognitionDate = recognitionDate;
        this.status = status;
        this.imageUrl = imageUrl;
    }

    // Getters & Setters
    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getLicensePlate() {
        return licensePlate;
    }

    public void setLicensePlate(String licensePlate) {
        this.licensePlate = licensePlate;
    }

    public LocalDate getRecognitionDate() {
        return recognitionDate;
    }

    public void setRecognitionDate(LocalDate recognitionDate) {
        this.recognitionDate = recognitionDate;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getImageUrl() {
        return imageUrl;
    }

    public void setImageUrl(String imageUrl) {
        this.imageUrl = imageUrl;
    }

    public ViolationType getViolationType() {
        return violationType;
    }

    public void setViolationType(ViolationType violationType) {
        this.violationType = violationType;
    }

    public String getVerificationStatus() {
        return verificationStatus;
    }

    public void setVerificationStatus(String verificationStatus) {
        this.verificationStatus = verificationStatus;
    }

    public Long getPenaltyAmount() {
        return penaltyAmount;
    }

    public void setPenaltyAmount(Long penaltyAmount) {
        this.penaltyAmount = penaltyAmount;
    }

    public String getNotes() {
        return notes;
    }

    public void setNotes(String notes) {
        this.notes = notes;
    }
}

