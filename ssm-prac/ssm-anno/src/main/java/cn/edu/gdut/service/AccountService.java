package cn.edu.gdut.service;

import cn.edu.gdut.entity.Account;

import java.util.List;

public interface AccountService {
    List<Account> findAll();
    int insert(Account account);
    int update(Account account);
    int delete(int id);
}
