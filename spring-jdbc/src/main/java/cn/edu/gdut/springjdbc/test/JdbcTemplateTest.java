package cn.edu.gdut.springjdbc.test;

import com.mchange.v2.c3p0.ComboPooledDataSource;
import org.junit.Test;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;
import org.springframework.jdbc.core.JdbcTemplate;

import java.beans.PropertyVetoException;

public class JdbcTemplateTest {

    /**
     * 测试JDBC模板开发
     */
    @Test
    public void test1() throws PropertyVetoException {
        // 创建数据源对象
        ComboPooledDataSource dataSource = new ComboPooledDataSource();  // C3P0数据源
        dataSource.setDriverClass("com.mysql.cj.jdbc.Driver");
        dataSource.setJdbcUrl("jdbc:mysql://localhost:3306/db4j");
        dataSource.setUser("root");
        dataSource.setPassword("GkJ_6889");

        JdbcTemplate jdbcTemplate = new JdbcTemplate();
        jdbcTemplate.setDataSource(dataSource);  // 设置数据源对象（要知道数据库在哪，拿到Connection对象
        
        // 执行操作
        int res = jdbcTemplate.update("insert into db4j.flowers values(?,?,?,?,?,?,?)",
                6, "康乃馨", "红、粉、白等", "春至秋", "母爱、尊敬", "阳光充足，排水良好", "花束、盆栽、庆典装饰");
        System.out.println(res);
    }
    
    @Test
    public void test2() {
        ApplicationContext applicationContext = new ClassPathXmlApplicationContext("classpath:applicationContext.xml");
        JdbcTemplate jdbcTemplate = (JdbcTemplate) applicationContext.getBean("jdbcTemplate");
        int res = jdbcTemplate.update("insert into db4j.flowers values(?,?,?,?,?,?,?)",
                7, "茉莉", "白色", "夏至秋", "纯洁、优雅", "温暖湿润，半阴环境", "观赏、制茶、香水原料");
        System.out.println(res);
    }
}
