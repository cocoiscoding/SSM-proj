package cn.edu.gdut.dao;

import cn.edu.gdut.entity.Account;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class AccountDaoImpl implements AccountDao {

    @Autowired
    private JdbcTemplate jdbcTemplate;

    @Override
    public List<Account> findAll() {
        String sql = "select * from db4j.account";
        return jdbcTemplate.query(sql, new BeanPropertyRowMapper<>(Account.class));
    }

    @Override
    public int insert(Account account) {
        String sql = "insert into db4j.account values ((select max(id)+1 from account a), ?, ?)";
        return jdbcTemplate.update(sql, account.getName(), account.getMoney());
    }

    @Override
    public int update(Account account) {
        String sql = "update db4j.account set name = ?, money = ? where id = ?";
        return jdbcTemplate.update(sql, account.getName(), account.getMoney(), account.getId());
    }

    @Override
    public int delete(int id) {
        String sql = "delete from db4j.account where id = ?";
        return jdbcTemplate.update(sql, id);
    }
}
