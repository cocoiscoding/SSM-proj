package cn.edu.gdut.service;

import cn.edu.gdut.entity.Account;

import java.util.List;

public interface AccountService {
    List<Account> queryAll();
    int insert(Account account);
}
