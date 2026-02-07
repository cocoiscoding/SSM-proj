package cn.edu.gdut.springaop.proxy.jdk;

public class Advice {
    public void before() {
        System.out.println("前置增强...");
    }

    public void after() {
        System.out.println("后置增强...");
    }
}
