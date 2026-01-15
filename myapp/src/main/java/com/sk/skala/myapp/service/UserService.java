package com.sk.skala.myapp.service;

import com.sk.skala.myapp.domain.User;
import com.sk.skala.myapp.repository.UserRepository;

import org.springframework.transaction.annotation.Transactional;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;

import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import java.util.*;
import java.util.stream.Collectors;

@Slf4j
@Service
@Validated //Method Validation AOP Proxy 활성화
@Transactional
public class UserService {

    private final UserRepository userRepository;

    // 생성자 주입
    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    // Async 비동기 처리 메서드
    @Async
    public void sendWelcomeLog(String name) {
        try {
            log.info(">> [비동기 작업 시작] '{}' 유저에 대한 사후 로깅을 진행합니다. (3초 대기 예정)", name);
            Thread.sleep(3000); // 비동기 작동 확인을 위한 인위적 지연
            log.info(">> [비동기 작업 완료] '{}' 유저 사후 처리 로그 기록 성공!", name);
        } catch (InterruptedException e) {
            log.error("비동기 작업 중 오류 발생", e);
            Thread.currentThread().interrupt();
        }
    }
    

    // 이름 필터는 Service 계층에서 처리 (선택적)
    @Transactional(readOnly = true)
    public List<User> findAll(Optional<String> name) {
        Collection<User> all = userRepository.findAll();

        if (name.isPresent()) {
            String search = name.get();
            return all.stream()
                    .filter(u -> u.getName() != null && u.getName().equalsIgnoreCase(search))
                    .collect(Collectors.toList());
        }
        return new ArrayList<>(all);
    }
    @Transactional(readOnly = true)
    public Optional<User> findById(long id) {
        return userRepository.findById(id);
    }
    @Transactional
    public User create(User user) {
        // id가 없으면 Repository가 자동 생성
        return userRepository.save(user);
    }
    @Transactional
    public Optional<User> update(long id, User updated) {
        // 5. JPA는 save()를 통해 생성과 수정을 모두 처리합니다 (update -> save).
        try {
            return Optional.of(userRepository.save(updated));
        } catch (NoSuchElementException e) {
            return Optional.empty();
        }
    }
    @Transactional
    // 기존 boolean 시그니처 유지
    public boolean delete(long id) {
        Optional<User> existed = userRepository.findById(id);
        userRepository.deleteById(id); // 존재하지 않아도 무시
        return existed.isPresent();
    }
}


