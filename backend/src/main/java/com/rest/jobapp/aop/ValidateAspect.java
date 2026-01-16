package com.rest.jobapp.aop;



import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

@Component
@Aspect
public class ValidateAspect {
    private static final Logger LOGGER= LoggerFactory.getLogger(PerformanceTracker.class);


    @Around("execution(* com.rest.jobapp.service.JobService.*(..)) && args(postId)")
    public Object validateAndUpdate(ProceedingJoinPoint jp,int postId) throws Throwable {
        if(postId<0){
            postId = -postId;
        }


        Object  obj = jp.proceed(new Object[]{postId});



        return obj;
    }
}
