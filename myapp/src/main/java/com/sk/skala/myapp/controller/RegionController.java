package com.sk.skala.myapp.controller;

import com.sk.skala.myapp.domain.Region;
import com.sk.skala.myapp.service.RegionService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/regions")
@RequiredArgsConstructor // final 필드에 대한 생성자를 자동으로 생성하여 주입해줌
public class RegionController {

    private final RegionService regionService;

    // 전체 조회
    @GetMapping
    public List<Region> list() {
        return regionService.findAll();
    }

    // 단건 조회
    @GetMapping("/{id}")
    public ResponseEntity<Region> get(@PathVariable Long id) {
        return regionService.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // 생성
    @PostMapping
    public ResponseEntity<Region> create(@RequestBody Region region) {
        return new ResponseEntity<>(regionService.create(region), HttpStatus.CREATED);
    }

    // 수정
    @PutMapping("/{id}")
    public ResponseEntity<Region> update(@PathVariable Long id, @RequestBody Region updated) {
        return regionService.update(id, updated)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // 삭제
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        return regionService.delete(id) 
                ? ResponseEntity.noContent().build() 
                : ResponseEntity.notFound().build();
    }
}