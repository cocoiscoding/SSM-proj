package cn.edu.gdut.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.EnableAspectJAutoProxy;
import org.springframework.jdbc.datasource.DataSourceTransactionManager;
import org.springframework.transaction.TransactionManager;
import org.springframework.transaction.annotation.EnableTransactionManagement;

import javax.sql.DataSource;

/**
 * 业务层配置类：Service、aop、tx（事务）
 * 1. service相关（包扫描）
 * 2. aop注解打开！Before、After……
 * 3，声明式事务管理：
 * 1）配置事务管理器 TransactionManager --- DataSourceTransactionManager；
 * 2）@Transactional注解的开启！
 */

@Configuration  // 这是个配置类
@EnableAspectJAutoProxy  // 开启aop注解！
@EnableTransactionManagement  // 开启事务注解！
@ComponentScan({"cn.edu.gdut.service"})  // 扫包
public class ServiceJavaConfig {
    @Bean  // 加到IoC容器
    public TransactionManager transactionManager(DataSource dataSource) {
        DataSourceTransactionManager transactionManager = new DataSourceTransactionManager();
        // 这里要设置dataSource，传参传进来吧
        transactionManager.setDataSource(dataSource);

        return transactionManager;
    }
}
