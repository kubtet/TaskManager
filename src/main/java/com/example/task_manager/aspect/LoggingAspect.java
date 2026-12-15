package com.example.task_manager.aspect;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.AfterReturning;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.stereotype.Component;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Aspect
@Component
public class LoggingAspect {
    private static final Logger logger = LoggerFactory.getLogger(LoggingAspect.class);
    @Before("execution(* com.example.task_manager.controller.*.*(..))")
    public void logBefore(JoinPoint joinPoint) {
        logger.info("Before: {}", joinPoint.getSignature().getName());
    }


    @AfterReturning(value = "execution(* com.example.task_manager.controller.*.*(..))", returning = "result")
    public void logAfterReturning(JoinPoint joinPoint, Object result) {
        logger.info("After returned with value: {}", joinPoint.getSignature().getName(), result);
    }
}
