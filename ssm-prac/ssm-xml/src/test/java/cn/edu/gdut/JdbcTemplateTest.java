package cn.edu.gdut;

import cn.edu.gdut.controller.AccountController;
import cn.edu.gdut.entity.Account;
import org.junit.jupiter.api.Test;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;

import java.util.List;

public class JdbcTemplateTest {
    @Test
    public void test1() {
        ApplicationContext applicationContext = new ClassPathXmlApplicationContext("springConfig.xml");
        JdbcTemplate jdbcTemplate = applicationContext.getBean(JdbcTemplate.class);

        String sql = "select * from account";
        List<Account> accountList = jdbcTemplate.query(sql, new BeanPropertyRowMapper<>(Account.class));
        for (Account a : accountList) {
            System.out.println(a);
        }
    }

    @Test
    public void test2() {
        ApplicationContext applicationContext = new ClassPathXmlApplicationContext("springConfig.xml");
        AccountController controller = applicationContext.getBean(AccountController.class);
        List<Account> accountList = controller.findAll();
        for (Account a : accountList) {
            System.out.println(a);
        }
    }

    @Test
    public void test3() {
        ApplicationContext applicationContext = new ClassPathXmlApplicationContext("springConfig.xml");
        AccountController controller = applicationContext.getBean(AccountController.class);

        Account account = new Account();
        account.setName("Coco");
        account.setMoney(2000);

        int count = controller.insert(account);
        System.out.println(count);
    }

    @Test
    public void test4() {
        ApplicationContext applicationContext = new ClassPathXmlApplicationContext("springConfig.xml");
        AccountController controller = applicationContext.getBean(AccountController.class);

        Account account = new Account();
        account.setId(3);
        account.setName("Linda");
        account.setMoney(400);

        int count = controller.update(account);
        System.out.println(count);
    }

    @Test
    public void test5() {
        ApplicationContext applicationContext = new ClassPathXmlApplicationContext("springConfig.xml");
        AccountController controller = applicationContext.getBean(AccountController.class);

        int count = controller.delete(3);
        System.out.println(count);
    }
}
