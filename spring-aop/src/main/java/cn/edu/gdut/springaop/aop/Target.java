package cn.edu.gdut.springaop.aop;

public class Target implements TargetInterface {
    @Override
    public void save() {
        System.out.println("save running =======");
    }
}
