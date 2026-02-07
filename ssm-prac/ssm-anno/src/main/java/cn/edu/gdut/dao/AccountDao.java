package cn.edu.gdut.dao;

import cn.edu.gdut.entity.Account;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface AccountDao {
    List<Account> findAll();
    int insert(Account account);
    int update(Account account);
    int delete(int id);
}
