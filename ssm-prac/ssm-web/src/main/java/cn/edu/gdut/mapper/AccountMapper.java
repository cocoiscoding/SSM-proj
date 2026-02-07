package cn.edu.gdut.mapper;

import cn.edu.gdut.entity.Account;

import java.util.List;

public interface AccountMapper {
    List<Account> showAccountList();

    int addAccount(Account account);
}
