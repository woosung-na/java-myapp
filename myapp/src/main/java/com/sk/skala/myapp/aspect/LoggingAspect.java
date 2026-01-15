package com.sk.skala.myapp.aspect;

import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.stereotype.Component;

@Slf4j
@Aspect
@Component // 스프링이 AOP로 인식하게 하는 핵심!
public class LoggingAspect {

    // 컨트롤러의 모든 메서드를 대상으로 실행 시간을 측정합니다.
    @Around("execution(* com.sk.skala.myapp.controller.UserController.*(..))")
    public Object logExecutionTime(ProceedingJoinPoint joinPoint) throws Throwable {
        long start = System.currentTimeMillis(); // 메서드 시작 시간

        Object proceed = joinPoint.proceed(); // 실제 메서드(getAllUsers 등) 실행

        long executionTime = System.currentTimeMillis() - start; // 소요 시간 계산

        // 터미널에 눈에 띄게 출력
        log.info("====================================================");
        log.info(">>> [AOP 측정] 메서드: {}", joinPoint.getSignature().toShortString());
        log.info(">>> [AOP 측정] 실행 시간: {}ms", executionTime);
        log.info("====================================================");

        return proceed;
    }
}