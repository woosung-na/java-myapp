package com.sk.skala.myapp.config;

import com.sk.skala.myapp.domain.Region;
import com.sk.skala.myapp.domain.User;
import com.sk.skala.myapp.repository.RegionRepository;
import com.sk.skala.myapp.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

@Slf4j
@Component
@RequiredArgsConstructor
public class DataInitializer implements CommandLineRunner {

    private final UserRepository userRepository;
    private final RegionRepository regionRepository;

    @Override
    @Transactional
    public void run(String... args) throws Exception {
        log.info("초기 데이터 설정 시작");

        // 1. Region 데이터 생성 및 저장
        Region seoul = regionRepository.save(new Region(null, "서울"));
        Region busan = regionRepository.save(new Region(null, "부산"));

        // 2. User 데이터를 Builder 패턴으로 생성 (ManyToOne 관계 설정)
        userRepository.save(User.builder()
                .name("alice")
                .email("alice@example.com")
                .region(seoul)
                .build());

        userRepository.save(User.builder()
                .name("bob")
                .email("bob@example.com")
                .region(busan)
                .build());

        userRepository.save(User.builder()
                .name("charlie")
                .email("charlie@example.com")
                .region(seoul)
                .build());

        log.info("초기 데이터 설정 완료");
    }
}