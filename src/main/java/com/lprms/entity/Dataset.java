package com.lprms.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.*;
import java.util.List;

@Entity
@Table(name = "tblDataSet")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Dataset {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(nullable = false, length = 50)
    private String bienSo;
    
    @Column(length = 500)
    private String moTa;
    
    @Column(length = 255)
    private String imageFile;
    
    @OneToMany(mappedBy = "dataset", fetch = jakarta.persistence.FetchType.LAZY, cascade = CascadeType.ALL)
    @JsonIgnore
    private List<TrainingDatasetMapping> trainingMappings;
}
