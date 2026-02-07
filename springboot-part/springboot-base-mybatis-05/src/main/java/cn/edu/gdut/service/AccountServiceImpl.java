package cn.edu.gdut.service;

import cn.edu.gdut.entity.Account;
import cn.edu.gdut.mapper.AccountMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class AccountServiceImpl implements AccountService {

    @Autowired
    private AccountMapper accountMapper;

    @Override
    public List<Account> queryAll() {
        List<Account> accountList = accountMapper.queryAll();
        for (Account a: accountList){
            System.out.println(a);
        }
        return accountList;
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public int insert(Account account) {
        int row = accountMapper.insert(account);
//        int r = 1/0;
        return row;
    }
}
