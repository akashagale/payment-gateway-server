package com.stripe.payments;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.stereotype.Component;

import lombok.extern.slf4j.Slf4j;

@Aspect
@Component
@Slf4j
public class LoggingAspect {

    @Before("execution(* com.stripe.payments.*.*(..))")
    public void logMethodName(JoinPoint joinPoint) {
        log.info("Class name: "+joinPoint.getTarget().getClass().getName());
        log.info("Executing method: " + joinPoint.getSignature().getName() );
        log.info("Method arguments: "+joinPoint.getArgs());
        log.info(""+joinPoint.getSignature().toString());
    }
}