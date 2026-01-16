package com.rest.jobapp.aop;


import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

@Component
@Aspect
public class PerfomanceTracker {
    private static final Logger LOGGER= LoggerFactory.getLogger(PerfomanceTracker.class);


    @Around("execution(* com.rest.jobapp.service.*(..))");
    public void monitorTime(){
        long start = System.currentTimeMillis();


        long end = System.currentTimeMillis();

        LOGGER.info("Time taken " + (end-start)+"ms");

    }
}
