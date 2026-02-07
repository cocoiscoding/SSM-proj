package cn.edu.gdut.springdatasource.controller;

import cn.edu.gdut.springdatasource.service.UserService;
import cn.edu.gdut.springdatasource.service.UserServiceImpl;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

// 以后可以写@Controller
public class UserController {
    public static void main(String[] args) {
//        ApplicationContext context = new ClassPathXmlApplicationContext("applicationContext.xml");
//        UserService service = (UserService) context.getBean("userService");
//        service.save();


        UserService userService = new UserServiceImpl();
    }
}
