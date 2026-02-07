package cn.edu.gdut.springtx.controller;

import cn.edu.gdut.springtx.service.AccountService;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class AccountController {
    public static void main(String[] args) {
        ApplicationContext applicationContext = new ClassPathXmlApplicationContext("applicationContext.xml");
        AccountService service = applicationContext.getBean(AccountService.class);
        service.transfer("Tom", "Lucy", 500);
    }
}
