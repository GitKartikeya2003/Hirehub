package com.kartikeya.HireHubREST.aop;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

@Component
@Aspect
public class LoggingAspect {


    private static final Logger LOGGER = LoggerFactory.getLogger(LoggingAspect.class);


    //    @Before("execution(* com.kartikeya.HireHubREST.service.JobService.*(..))")     //return type,c lass name , method name, args
//    public void logMethodCall(){
//        LOGGER.info("Method Called");
//    }
    @Before("execution(* com.kartikeya.HireHubREST.service.JobService.getJob(..))")
    //return type,c lass name , method name, args
    public void logMethodCall(JoinPoint jp) {
        LOGGER.info("Method Called {}", jp.getSignature().getName());

    }       //this is for before executing the code


    @After("execution(* com.kartikeya.HireHubREST.service.JobService.getJob(..)) || execution(* com.kartikeya.HireHubREST.service.JobService.updateJob(..))")
    //return type,c lass name , method name, args                                   use || for more than 1 functions
    public void logMethodExecuted(JoinPoint jp) {
        LOGGER.info("Method Executed  {}", jp.getSignature().getName());

    }       //this is for after executing the code


    @AfterThrowing("execution(* com.kartikeya.HireHubREST.service.JobService.getJob(..))")
    //return type,c lass name , method name, args
    public void logMethodCrash(JoinPoint jp) {
        LOGGER.info("Method has some issues  {}", jp.getSignature().getName());

    }   //this is for when method has some issues


    @AfterReturning("execution(* com.kartikeya.HireHubREST.service.JobService.getJob(..))")
    //return type,c lass name , method name, args
    public void logMethodExecutedSuccess(JoinPoint jp) {
        LOGGER.info("Method Executed Successfully  {} ", jp.getSignature().getName());

    }       //this is when method has no issues and has been executed successfully




}
