package com.sk.skala.myapp.controller;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import com.sk.skala.myapp.domain.User;
import com.sk.skala.myapp.domain.UserResponseDTO;
import com.sk.skala.myapp.service.UserService;
import com.sk.skala.myapp.annotation.TrackTime;

import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
// 로그 기록 도와주는 annotation

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@Slf4j // log 도움 역할
@RestController //
@Validated
@RequestMapping("/api")
public class UserController {
    private final UserService userService;

    //생성자 주입 (@Autowired 생략 가능)
    public UserController(UserService userService) {
        this.userService = userService;
    }
    
    @TrackTime(thresholdMs = 500) //메서드 실행 시간 측정 AOP 적용
    @GetMapping("/users")
    public List<UserResponseDTO> getAllUsers(@RequestParam Optional<String> name) {
        log.info("getAllUsers called");
        return userService.findAll(name).stream()
                .map(UserResponseDTO::fromEntity) //엔티티를 DTO로 변환
                .toList();
    }

    // 특정 사용자 조회
    @GetMapping("/users/{id}")
    public ResponseEntity<UserResponseDTO> getUserById(@PathVariable long id) {
        log.info("getUserById called with id: {}", id);
        return userService.findById(id)
                .map(UserResponseDTO::fromEntity)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // 사용자 생성
    @PostMapping("/users")
    public ResponseEntity<UserResponseDTO> createUser(@Valid @RequestBody User user) {
        log.info("createUser called with user: {}", user);
        User createdUser = userService.create(user);

        // 비동기 메서드 호출
        userService.sendWelcomeLog(createdUser.getName());
        return new ResponseEntity<>(UserResponseDTO.fromEntity(createdUser), HttpStatus.CREATED);
    }

    // 사용자 수정
    @PutMapping("/users/{id}")
    public ResponseEntity<UserResponseDTO> updateUser(@PathVariable long id, @RequestBody User updatedUser) {
        return userService.update(id, updatedUser)
                .map(UserResponseDTO::fromEntity)
                .map(dto -> new ResponseEntity<>(dto, HttpStatus.OK))
                .orElse(new ResponseEntity<>(HttpStatus.NOT_FOUND));
    }

    // 사용자 삭제
    @DeleteMapping("/users/{id}")
    public ResponseEntity<Void> deleteUser(@PathVariable long id) {
        return userService.delete(id) ? ResponseEntity.noContent().build()
                : ResponseEntity.notFound().build();
    }
}
