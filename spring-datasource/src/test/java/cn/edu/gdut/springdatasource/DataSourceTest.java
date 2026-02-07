package cn.edu.gdut.springdatasource;

import com.alibaba.druid.pool.DruidDataSource;
import com.mchange.v2.c3p0.ComboPooledDataSource;
import org.junit.jupiter.api.Test;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import javax.sql.DataSource;
import java.sql.Connection;
import java.util.ResourceBundle;

public class DataSourceTest {
    @Test
    public void test1() throws Exception {  // 测试手动创建C3P0数据源
        ComboPooledDataSource dataSource = new ComboPooledDataSource();  // 创建数据源对象

        // 配置一些参数
        dataSource.setDriverClass("com.mysql.cj.jdbc.Driver");
        dataSource.setJdbcUrl("jdbc:mysql://localhost:3306/");
        dataSource.setUser("root");
        dataSource.setPassword("GkJ_6889");

        // 获取连接
        Connection connection = dataSource.getConnection();
        System.out.println(connection);

        // 关闭连接
        connection.close();
    }

    @Test
    public void test2() throws Exception {  // 手动创建Druid数据源
        DruidDataSource dataSource = new DruidDataSource();  // 创建数据源对象

        // 设置一些参数
        dataSource.setDriverClassName("com.mysql.cj.jdbc.Driver");
        dataSource.setUrl("jdbc:mysql://localhost:3306/");
        dataSource.setUsername("root");
        dataSource.setPassword("GkJ_6889");

        // 获取连接
        Connection connection = dataSource.getConnection();
        System.out.println(connection);

        // 关闭连接
        connection.close();
    }

    @Test
    public void test3() throws Exception {  // 手动创建C3P0数据源（读properties文件）
        // 读取配置文件
        ResourceBundle resourceBundle = ResourceBundle.getBundle("application");
        String driver = resourceBundle.getString("jdbc.driver");
        String url = resourceBundle.getString("jdbc.url");
        String username = resourceBundle.getString("jdbc.username");
        String password = resourceBundle.getString("jdbc.password");

        // 创建数据源对象
        ComboPooledDataSource dataSource = new ComboPooledDataSource();
        dataSource.setDriverClass(driver);
        dataSource.setJdbcUrl(url);
        dataSource.setUser(username);
        dataSource.setPassword(password);

        // 创建链接
        Connection connection = dataSource.getConnection();
        System.out.println(connection);

        // 关闭资源
        connection.close();
    }

    @Test
    public void test4() throws Exception {  // 通过Spring容器拿到数据源对象
        // 读配置文件拿到上下文
        ApplicationContext applicationContext = new ClassPathXmlApplicationContext("applicationContext.xml");

        // 拿到Bean
//        DataSource dataSource = (DataSource) applicationContext.getBean("dataSource");  // 拿到Bean，需要强转
        DataSource dataSource = applicationContext.getBean("dataSource", DataSource.class);  // 这样拿也行

        // 拿到连接
        Connection connection = dataSource.getConnection();
        System.out.println(connection);

        // 释放连接
        connection.close();
    }
}
