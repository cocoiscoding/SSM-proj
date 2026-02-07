package cn.gdut.springquickstart.test;

import cn.gdut.springquickstart.dao.UserDao;
import org.junit.jupiter.api.Test;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class SpringTest {
    @Test
    public void testScope(){
        ApplicationContext context = new ClassPathXmlApplicationContext("applicationContext.xml");
        UserDao dao1 = (UserDao) context.getBean("userDao");
        System.out.println(dao1);
    }
}
