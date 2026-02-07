package cn.edu.gdut.springtxanno.controller;

import cn.edu.gdut.springtxanno.service.AccountService;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.support.ClassPathXmlApplicationContext;

@ComponentScan("cn.edu.gdut.springtxanno")
public class AccountController {
    public static void main(String[] args) {
        ApplicationContext ctx = new ClassPathXmlApplicationContext("applicationContext.xml");
        AccountService accountService = (AccountService) ctx.getBean("accountService");
        accountService.transfer("Tom", "Lucy", 500);
    }
}
