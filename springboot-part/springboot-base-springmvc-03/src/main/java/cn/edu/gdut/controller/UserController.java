package cn.edu.gdut.controller;

import cn.edu.gdut.entity.User;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

@Controller
@RequestMapping("/user")
public class UserController {

    @GetMapping("/getUser")
    @ResponseBody
    public User getUser(){
        User user = new User();
        user.setUsername("xiaoGuo");
        user.setPassword("123456");
        user.setAge(24);
        user.setGender("female");

        return user;
    }
}
