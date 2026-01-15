package com.sk.skala.myapp.annotation;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Target(ElementType.METHOD) // 메서드에 붙일 수 있게 설정
@Retention(RetentionPolicy.RUNTIME) // 실행 시점까지 유지
public @interface TrackTime {
    long thresholdMs() default 10; // 실행 시간이 이 값을 넘으면 경고 출력용
}