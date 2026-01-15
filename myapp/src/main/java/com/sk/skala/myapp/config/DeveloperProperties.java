package com.sk.skala.myapp.config;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

import com.sk.skala.myapp.domain.Owner;
import com.sk.skala.myapp.domain.Team;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@ConfigurationProperties(prefix = "developer")
@Component
@Data
@AllArgsConstructor
@NoArgsConstructor
public class DeveloperProperties {
    private Owner owner;
    private Team team;
    
}
