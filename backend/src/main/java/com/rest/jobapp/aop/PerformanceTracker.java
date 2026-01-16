package com.rest.jobapp.aop;


import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

@Component
@Aspect
public class PerformanceTracker {
    private static final Logger LOGGER= LoggerFactory.getLogger(PerformanceTracker.class);


    @Around("execution(* com.rest.jobapp.service.JobService.*(..))")
    public Object monitorTime(ProceedingJoinPoint jp) throws Throwable {
        long start = System.currentTimeMillis();

              Object  obj = jp.proceed();
        long end = System.currentTimeMillis();

        LOGGER.info("Time taken " + (end-start)+"ms");
        return obj;
    }
}
