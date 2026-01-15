package com.sk.skala.myapp.domain;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class DeveloperInfo {
    private Owner owner;
    private Team team;
}
