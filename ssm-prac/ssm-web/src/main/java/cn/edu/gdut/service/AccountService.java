package cn.edu.gdut.service;

import cn.edu.gdut.entity.Account;
import cn.edu.gdut.mapper.AccountMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AccountService {
    @Autowired
    private AccountMapper accountMapper;

    public List<Account> showAccountList(){
        return accountMapper.showAccountList();
    }

    public int addAccount(Account account){
        account.setMoney(0);
        return accountMapper.addAccount(account);
    }
}
