package com.sk.skala.myapp.domain;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class UserResponseDTO {
    private Long id;
    private String name;
    private String email;
    private String regionName; // Region객체 전체가 아닌 이름만 추출해서 전달

    //Entity를 DTO로 변환하는 정적 메서드
    public static UserResponseDTO fromEntity(User user) {
        return UserResponseDTO.builder()
                .id(user.getId())
                .name(user.getName())
                .email(user.getEmail())
                // 핵심: region 객체를 통째로 전달하는 것이 아니라, 필드값만 추출합니다.
                .regionName(user.getRegion() != null ? user.getRegion().getName() : "미지정")
                .build();
}
}
