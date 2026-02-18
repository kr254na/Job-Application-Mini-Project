package com.krishna.SpringBootRest.aop;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

@Component
@Aspect
public class LoggingAspect
{
    private static final Logger LOGGER= LoggerFactory.getLogger(LoggingAspect.class);
    @Before("execution(* com.krishna.SpringBootRest.service.JobService.*(..))")
    public void logMethodCall(JoinPoint jp)
    {
        LOGGER.info("Method Called - "+jp.getSignature());
    }
    @After("execution(* com.krishna.SpringBootRest.service.JobService.*(..))")
    public void logMethodExecuted(JoinPoint jp)
    {
        LOGGER.info("Method Executed - "+jp.getSignature().getName());
    }
    @AfterThrowing("execution(* com.krishna.SpringBootRest.service.JobService.*(..))")
    public void logMethodCrash(JoinPoint jp)
    {
        LOGGER.info("Method Crashed - "+jp.getSignature().getName());
    }
    @AfterReturning("execution(* com.krishna.SpringBootRest.service.JobService.*(..))")
    public void logMethodExecutedSuccess(JoinPoint jp)
    {
        LOGGER.info("Method Executed Successfully- "+jp.getSignature().getName());
    }
}
