package com.cdac.aspects;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.After;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class AuditingAspect {

	// * com.cdac.service.*.delete*(..)
	// * -> any return type
	// 2nd* -> all sub packages/Classes
	// 3rd * -> all method names
	// . . -> any method parameters

	@Around("execution(* com.cdac.service.*.*(..))")
	public Object measureTimeOfExecution(ProceedingJoinPoint pjp) throws Throwable {

		long startTime = System.currentTimeMillis();

		Object result = pjp.proceed();

		long endTime = System.currentTimeMillis();

		long totalExecutionTime = endTime - startTime;

		System.out.println(pjp.getSignature().getName() + "executed in " + totalExecutionTime + " ms");

		return result;
	}

}
