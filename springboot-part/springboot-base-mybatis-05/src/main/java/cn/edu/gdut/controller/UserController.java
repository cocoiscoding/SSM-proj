package cn.edu.gdut.controller;

import cn.edu.gdut.entity.Account;
import cn.edu.gdut.service.AccountService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Slf4j
@Controller
@RequestMapping("/user")
public class UserController {
    @Autowired
    private AccountService accountService;

    @GetMapping("/list")
    @ResponseBody
    public List<Account> getList(){
        return accountService.queryAll();
    }

    @GetMapping("/add")
    @ResponseBody
    public int add(){
        Account account = new Account();
        account.setName("xiaoGuo");
        account.setMoney(200);
        return accountService.insert(account);
    }
}
