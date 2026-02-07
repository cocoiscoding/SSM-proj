package cn.edu.gdut.controller;

import cn.edu.gdut.entity.Account;
import cn.edu.gdut.service.AccountService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;

import java.util.List;

@Controller
public class AccountController {
    @Autowired
    private AccountService accountService;

    public List<Account> findAll() {
        return accountService.findAll();
    }

    public int insert(Account account) {
        return accountService.insert(account);
    }

    public int update(Account account) {
        return accountService.update(account);
    }

    public int delete(int id) {
        return accountService.delete(id);
    }
}
