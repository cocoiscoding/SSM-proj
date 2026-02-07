package cn.edu.gdut.springaop.anno;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.*;
import org.springframework.stereotype.Component;

@Component("myAspect")
@Aspect  // 告诉spring这是个切面
public class MyAspect {
    @Pointcut("execution(* cn.edu.gdut.springaop.anno.Target.save())")
    public void pointCut() {}

//    @Before("execution(* cn.edu.gdut.springaop.anno.Target.save())")
    @Before("pointCut()")
    public void before(){
        System.out.println("前置增强 ********");
    }

//    @After("execution(* cn.edu.gdut.springaop.anno.Target.save())")
    @After("pointCut()")
    public void after(){
        System.out.println("后置增强 ==========");
    }

//    @Around("execution(* cn.edu.gdut.springaop.anno.Target.save())")
    @Around("pointCut()")
    public Object around(ProceedingJoinPoint pjp) throws Throwable {
        System.out.println("环绕前增强...");
        Object obj = pjp.proceed();  // 执行pointcut方法
        System.out.println("环绕后增强...");
        return obj;
    }
}
