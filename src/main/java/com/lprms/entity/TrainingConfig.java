package com.lprms.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import com.lprms.entity.enums.TrainingStatus;
import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.*;
import java.util.List;

@Entity
@Table(name = "tblThongSoTrain")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class TrainingConfig {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(nullable = false)
    private Integer soLuongMau;
    
    @Column(nullable = false)
    private Integer batchSize;
    
    @Column(nullable = false)
    private Integer epochs;
    
    @Column
    private Boolean earlyStopping = true;
    
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private TrainingStatus trangThai = TrainingStatus.RUNNING;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "moHinh_id", nullable = false)
    private Model moHinh;
    
    @OneToOne(mappedBy = "trainingConfig", fetch = jakarta.persistence.FetchType.LAZY, cascade = CascadeType.ALL)
    @JsonIgnore
    private TrainingResult trainingResult;
    
    @OneToMany(mappedBy = "trainingConfig", fetch = jakarta.persistence.FetchType.LAZY, cascade = CascadeType.ALL)
    @JsonIgnore
    private List<TrainingDatasetMapping> datasetMappings;
}
