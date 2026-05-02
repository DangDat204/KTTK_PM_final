package com.lprms.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.*;
import java.util.List;

@Entity
@Table(name = "tblLoaiViPham")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class ViolationType {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(nullable = false, length = 100)
    private String tenLoai;
    
    @Column
    private Long mucPhat;
    
    @Column(length = 500)
    private String moTa;
}
