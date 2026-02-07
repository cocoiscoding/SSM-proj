package cn.edu.gdut.advice;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.stereotype.Component;

@Component
@Aspect
public class LogAdvice {
    @Before("execution(* cn.edu.gdut.*.*.*(..))")
    public void before(JoinPoint joinPoint) throws Exception{
        String className = joinPoint.getTarget().getClass().getSimpleName();  // 类名
        String methodName = joinPoint.getSignature().getName();  // 方法名
        System.out.println(className + ": " + methodName + "() is running...");
    }
}
