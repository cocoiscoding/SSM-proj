package cn.edu.gdut.controller;

import cn.edu.gdut.entity.Account;
import cn.edu.gdut.service.AccountService;

import java.util.List;

public class AccountController {

    private AccountService accountService;

    public void setAccountService(AccountService accountService) {
        this.accountService = accountService;
    }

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
