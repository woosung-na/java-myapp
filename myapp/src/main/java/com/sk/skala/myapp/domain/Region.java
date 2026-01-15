package com.sk.skala.myapp.domain;

import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import lombok.Builder; // 추가
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table; // 추가
import lombok.Data;

@Data
@Entity
@Table(name = "regions") // 관례상 Entity name보다 Table name 설정을 권장합니다.
@NoArgsConstructor
@AllArgsConstructor
@Builder // 추가
public class Region {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String name;

    // DataInitializer에서 사용하기 위한 생성자
    public Region(String name) {
        this.name = name;
    }
}