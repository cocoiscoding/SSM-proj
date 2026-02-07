package cn.edu.gdut.dao;

import cn.edu.gdut.entity.Account;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;

import java.util.List;

public class AccountDaoImpl implements AccountDao {

    private JdbcTemplate jdbcTemplate;

    public void setJdbcTemplate(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    @Override
    public List<Account> findAll() {
        String sql = "select * from account";
        return jdbcTemplate.query(sql, new BeanPropertyRowMapper<>(Account.class));
    }

    @Override
    public int insert(Account account) {
        String sql = "insert into account values((select max(id)+1 from account a), ?, ?)";
        return jdbcTemplate.update(sql, account.getName(), account.getMoney());
    }

    @Override
    public int update(Account account) {
        String sql = "update account set name = ?, money = ? where id = ?";
        return jdbcTemplate.update(sql, account.getName(), account.getMoney(), account.getId());
    }

    @Override
    public int delete(int id) {
        String sql = "delete from account where id = ?";
        return jdbcTemplate.update(sql, id);
    }
}
