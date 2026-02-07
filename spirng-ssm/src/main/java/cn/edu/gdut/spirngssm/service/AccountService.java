package cn.edu.gdut.spirngssm.service;

import cn.edu.gdut.spirngssm.entity.Account;

import java.io.IOException;
import java.util.List;

public interface AccountService {
    void save(Account account) throws IOException;
    List<Account> findAll() throws IOException;
}
