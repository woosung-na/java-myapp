package com.sk.skala.myapp.controller;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.RequestEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.sk.skala.myapp.config.MyInfoProperties;

@RestController
@RequestMapping("/api")
public class AOPController {
    private final MyInfoProperties myInfoProperties;

    @Value("${spring.application.name}")
    private String appName;

    public AOPController(MyInfoProperties myInfoProperties) {
        this.myInfoProperties = myInfoProperties;
    }
    //

    @GetMapping("/info")
    public String getRequestInfo(RequestEntity<String> requestEntity) {

        String request = "request: Header: " + requestEntity.getHeaders() + "Body: " + requestEntity.getBody();

        System.out.println("\n\n--> Executing getMethodName method in AOPController. \n\n");

        return request;
    }
    //

    @GetMapping("/hello2")
    public String hello2() {
        System.out.println("\n\n --> hello controller method called \n\n");
        return "Hello World!";
    }
}
