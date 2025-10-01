package com.jfs.aspect;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.After;
import org.aspectj.lang.annotation.AfterThrowing;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.stereotype.Component;

import com.jfs.dto.EmployeeResponseDto;

import lombok.extern.slf4j.Slf4j;

@Aspect
@Component
@Slf4j
public class LoggingAspect {
	
//	@Before("execution(* com.jfs.service.impl.EmployeeServiceImpl.addEmployee(..))")
//	public void beforeAddEmployee(JoinPoint pj) {
//		log.info("Entering the method {}",pj.getSignature().getName());
//	}
//	@After("execution(* com.jfs.service.impl.EmployeeServiceImpl.addEmployee(..))")
//	public void afterAddEmployee(JoinPoint pj) {
//		log.info("Returning the method {}",pj.getSignature().getName());
//	}
	@Around("execution(* com.jfs.service.impl.EmployeeServiceImpl.addEmployee(..))")
	public EmployeeResponseDto aroundAddEmployee(ProceedingJoinPoint pj) throws Throwable {
		log.info("Entering the method {}",pj.getSignature().getName());
		
		Object proceed = pj.proceed();
		
		log.info("Returning the method {}",pj.getSignature().getName());
		return (EmployeeResponseDto)proceed;
	}
	
	@AfterThrowing("execution(* com.jfs.service.impl.EmployeeServiceImpl.*(..))")
	public void afterThrowing(JoinPoint jp) {
		log.info("Error thrown from : {}",jp.getSignature().getName());
	}	
	
}
