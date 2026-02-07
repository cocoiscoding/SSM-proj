package cn.edu.gdut.dao;

import cn.edu.gdut.entity.Account;

import java.util.List;

public interface AccountDao {
    List<Account> findAll();
    int insert(Account account);
    int update(Account account);
    int delete(int id);
}
