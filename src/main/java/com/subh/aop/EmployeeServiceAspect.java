package com.subh.aop;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.AfterReturning;
import org.aspectj.lang.annotation.AfterThrowing;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.stereotype.Component;

import lombok.extern.slf4j.Slf4j;


@Component
@Aspect
@Slf4j
public class EmployeeServiceAspect {
	
	@Before("execution(* com.subh.service.EmployeeService.*(..))")
	public void beforeLog(JoinPoint joinPoint) {
		log.info("method called:"+joinPoint.getSignature().getName());
	}
	
	@AfterReturning("execution(* com.subh.service.EmployeeService.*(..))")
	public void afterlog(JoinPoint joinPoint) {
		log.info("method executed :"+joinPoint.getSignature().getName());
	}

	@AfterThrowing("execution(* com.subh.service.EmployeeService.*(..))")
	public void exceptionLog(JoinPoint joinPoint,Exception exception) {
		log.error("Exception generated inside :"+joinPoint.getSignature().getName()+exception);
	}
	
	
	@Around("execution(* com.subh.service.EmployeeService.*(..))")
	public Object executionTimeLog(ProceedingJoinPoint joinPoint) {
		long starttime=System.currentTimeMillis();
		Object res=null;
		try {
			res=joinPoint.proceed();
			
		} catch (Throwable e) {
			// TODO: handle exception
		}
		long totaltime=System.currentTimeMillis()-starttime;
		log.info("Total time taken by "+joinPoint.getSignature().getName()+"is"+totaltime+"milisecond");
		return res;
		
	}
	
}
