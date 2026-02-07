package cn.edu.gdut;

import cn.edu.gdut.config.DataSourceConfig;
import cn.edu.gdut.controller.AccountController;
import cn.edu.gdut.entity.Account;
import org.junit.jupiter.api.Test;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import java.util.List;

public class JdbcTemplateTest {
    @Test
    public void test(){
        ApplicationContext applicationContext = new AnnotationConfigApplicationContext(DataSourceConfig.class);
        AccountController controller = applicationContext.getBean(AccountController.class);
        List<Account> accountList = controller.findAll();
        for (Account a : accountList) {
            System.out.println(a);
        }
    }
}
