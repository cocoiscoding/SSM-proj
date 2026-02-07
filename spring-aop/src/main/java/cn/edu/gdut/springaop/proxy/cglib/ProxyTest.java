package cn.edu.gdut.springaop.proxy.cglib;

public class ProxyTest {
    public static void main(String[] args) {
        final Target target = new Target();  // 目标对象
        Advice advice = new Advice();  // 增强对象

        // 动态生成的代理对象，基于cglib


    }
}
