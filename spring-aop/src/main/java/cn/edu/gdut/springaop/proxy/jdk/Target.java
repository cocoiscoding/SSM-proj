package cn.edu.gdut.springaop.proxy.jdk;

public class Target implements TargetInterface {
    @Override
    public void save() {
        System.out.println("save running =======");
    }
}
