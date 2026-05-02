package com.lprms.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.CreationTimestamp;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "tblKQTrain")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class TrainingResult {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @CreationTimestamp
    @Column(name = "`time`", nullable = false)
    private LocalDateTime time;
    
    @Column(name = "accuracy")
    private Double accuracy;
    
    @Column(name = "lossStart")
    private Double lossStart;
    
    @Column(name = "lossEnd")
    private Double lossEnd;
    
    @Column(name = "`precision`")
    private Double precision;
    
    @OneToOne(fetch = jakarta.persistence.FetchType.LAZY)
    @JoinColumn(name = "trainingConfig_id", nullable = false, unique = true)
    private TrainingConfig trainingConfig;
}
