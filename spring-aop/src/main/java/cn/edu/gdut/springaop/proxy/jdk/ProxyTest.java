package cn.edu.gdut.springaop.proxy.jdk;

import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;

public class ProxyTest {
    public static void main(String[] args) {
        final Target target = new Target();  // 目标对象

        Advice advice = new Advice();  // 增强对象

        TargetInterface proxy = (TargetInterface) Proxy.newProxyInstance(
                target.getClass().getClassLoader(),  // 目标对象的类加载器
                target.getClass().getInterfaces(),  // 目标对象的接口的字节码数组
                new InvocationHandler() {  // 调用代理对象的任何方法，实际上执行的这个invoke方法
                    @Override
                    public Object invoke(Object proxy, Method method, Object[] args) throws Throwable {
                        // 前置增强
                        advice.before();

                        // 执行目标方法
                        Object invoke = method.invoke(target, args);

                        // 后置增强
                        advice.after();

                        return invoke;
                    }
                }
        );

        // 调用代理对象的方法
        proxy.save();
    }
}
