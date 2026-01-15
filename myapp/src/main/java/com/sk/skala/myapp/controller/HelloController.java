package com.sk.skala.myapp.controller;
/* 
import java.util.HashMap;
import java.util.Map;
*/
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;  
import org.springframework.web.bind.annotation.RestController;

import com.sk.skala.myapp.domain.HelloResponse;
import com.sk.skala.myapp.domain.User;

import org.springframework.web.bind.annotation.RequestMapping;

import lombok.Data;

@RestController
@RequestMapping("/api")
public class HelloController {
    /*
    // Map으로 구성
    @GetMapping("/hello")
    public ResponseEntity<Map<String, String>> helloWorld() {
        Map<String, String> response = new HashMap<>();
        response.put("message", "HelloWorld");
        return new ResponseEntity<>(response, HttpStatus.OK);
    }
    */

    // Map 사용하지 않고 처리
    @GetMapping("/hello")
    public HelloResponse hello() {
        HelloResponse response = new HelloResponse();
        response.setMessage("HelloWorld");
        return response;
    }
    @GetMapping("/user")
    public User user() {
        User user = User.builder()
                        .id(1L)
                        .name("John Doe")
                        .email("John@example.com")
                        .build();
        return user;
    }

}
