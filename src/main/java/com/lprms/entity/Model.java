package com.lprms.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import com.lprms.entity.enums.ModelStatus;
import org.hibernate.annotations.CreationTimestamp;
import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.*;
import java.time.LocalDateTime;
import java.util.List;

@Entity
@Table(name = "tblMoHinh")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Model {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(nullable = false, length = 100)
    private String tenMoHinh;
    
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private ModelStatus trangThai = ModelStatus.NOT_TRAINED;
    
    @Column(nullable = false, length = 50)
    private String phienBan = "1.0";
    
    @Column(length = 255)
    private String kienTruc;
    
    @Column
    private Double doChinhXac = 0.0;
    
    @CreationTimestamp
    @Column(nullable = false)
    private LocalDateTime ngayTao;
    
    @OneToMany(mappedBy = "moHinh", fetch = jakarta.persistence.FetchType.LAZY, cascade = CascadeType.ALL)
    @JsonIgnore
    private List<TrainingConfig> trainingConfigs;
}
