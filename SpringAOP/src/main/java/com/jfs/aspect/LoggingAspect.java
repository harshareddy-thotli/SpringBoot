package com.jfs.aspect;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.After;
import org.aspectj.lang.annotation.AfterReturning;
import org.aspectj.lang.annotation.AfterThrowing;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.stereotype.Component;

import com.jfs.model.User;

import lombok.extern.slf4j.Slf4j;

@Aspect
@Component
@Slf4j
public class LoggingAspect {
	
//	@Before("execution(* com.jfs.service.UserService.save(..))") //execution - designator
//	public void beforeSaveUserLog() {  
//		log.info("Entered into saveUser");
//	}
	
//	@After("execution(* com.jfs.service.UserService.save(..))")
//	public void afterSaveUserLog() {
//		log.info("returning from the save user method");
//	}
//	
//	@Around("execution(* com.jfs.service.UserService.getUser(..))")
//	public User beforeUserLog(ProceedingJoinPoint joinPoint) throws Throwable {
//		log.info("Entered getUser");
//		
//		Object result = joinPoint.proceed();
//		
//		log.info("returning From getUser");
//		return (User)result;
//	}
	
	@Around("execution(* com.jfs.service.UserService.*(..))")
	public Object logEntryAndExit(ProceedingJoinPoint joinPoint) throws Throwable {
		log.info("Entered method : {} ",joinPoint.getSignature().getName());
		
		Object proceed = joinPoint.proceed();
		log.info("returning from method : {} ",joinPoint.getSignature().getName());
		 
		 return proceed;
	}
	
	@AfterThrowing(("execution(* com.jfs.service.UserService.getUser(..))"))
	public void userNotFounfLog() {
		log.error("User Id Not Found");
	}
	
	@AfterReturning(("execution(* com.jfs.service.UserService.getUser(..))"))
	public void getUserExit() {
		log.info("returning from getUser Method");
	}

}
