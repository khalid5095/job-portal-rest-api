package com.khalid.jobapp.aop;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.*;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;
import org.slf4j.Logger;

@Component
@Aspect
public class LoggingAspect {
    private static final Logger LOGGER= LoggerFactory.getLogger(LoggingAspect.class);
    // return type, class_name.method_name(args)
    @Before("execution(* com.khalid.jobapp.service.JobService.*(..))")
    public void logMethodCall(JoinPoint jp){
        LOGGER.info("Method called "+jp.getSignature().getName());
    }
    @After("execution(* com.khalid.jobapp.service.JobService.*(..)) || execution(* com.khalid.jobapp.service.JobService.*(..))")
    public void logMethodAfter(JoinPoint jp){
        LOGGER.info("Method Executed "+ jp.getSignature().getName());
    }
    @AfterThrowing("execution(* com.khalid.jobapp.service.JobService.*(..)) || execution(* com.khalid.jobapp.service.JobService.*(..))")
    public void logMethodInException(JoinPoint jp){
        LOGGER.info("Method with Exception "+ jp.getSignature().getName());
    }
    @AfterReturning("execution(* com.khalid.jobapp.service.JobService.*(..)) || execution(* com.khalid.jobapp.service.JobService.*(..))")
    public void logMethodSucces(JoinPoint jp){
        LOGGER.info("Method Succecful "+ jp.getSignature().getName());
    }
}
