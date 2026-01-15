package com.sk.skala.myapp.service;
import com.sk.skala.myapp.domain.Region;
import com.sk.skala.myapp.repository.RegionRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class RegionService {
    private final RegionRepository regionRepository;

    public List<Region> findAll() {
        return regionRepository.findAll();
    }

    public Optional<Region> findById(Long id) {
        return regionRepository.findById(id);
    }

    @Transactional
    public Region create(Region region) {
        return regionRepository.save(region);
    }

    @Transactional
    public Optional<Region> update(Long id, Region updated) {
        return regionRepository.findById(id).map(existing -> {
            existing.setName(updated.getName());
            return existing; // 더티 체킹에 의해 자동 저장됨
        });
    }

    @Transactional
    public boolean delete(Long id) {
        if (regionRepository.existsById(id)) {
            regionRepository.deleteById(id);
            return true;
        }
        return false;
    }
}