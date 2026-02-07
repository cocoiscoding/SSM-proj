package cn.edu.gdut.config;

import com.alibaba.druid.pool.DruidDataSource;
import org.mybatis.spring.SqlSessionFactoryBean;
import org.mybatis.spring.mapper.MapperScannerConfigurer;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.PropertySource;
import org.springframework.core.io.ClassPathResource;
import org.springframework.core.io.Resource;

import javax.sql.DataSource;

/**
 * Dao层配置类：连接池、sqlSessionFactory、mapper代理对象
 *
 * 这里是配置方式1：保留MyBatis的外部配hi文件
 * 但是有个问题：因为dataSource、sqlSessionFactory和mapperScannerConfigurer这三个Bean的创建是在这些jdbc配置之前的
 * 会出现@Value注解无法注入值（null）的问题
 * 所以要把它们分开
 */

@Configuration  // 这是配置类
//@PropertySource("classpath:jdbc.properties")  // 读取jdbc配置文件
public class MapperJavaConfig {
//    @Value("${jdbc.driver}")
//    private String driver;
//
//    @Value("${jdbc.url}")
//    private String url;
//
//    @Value("${jdbc.username}")
//    private String username;
//
//    @Value("${jdbc.password}")
//    private String password;
//
//    // 创建连接池，这里用的是Druid
//    @Bean
//    public DataSource dataSource() {
//        DruidDataSource dataSource = new DruidDataSource();
//        dataSource.setDriverClassName(driver);
//        dataSource.setUrl(url);
//        dataSource.setUsername(username);
//        dataSource.setPassword(password);
//
//        return dataSource;
//    }

    // 把sqlSessionFactory放到容器
    // MyBatis会提供一个 sqlSessionFactoryBean -> getObject() -> sqlSessionFactory实例化
    // 是的就是浪费你一个下午时间的那个
    // 注意：还需要外部指定MyBatis的配置xml
    @Bean
    public SqlSessionFactoryBean sqlSessionFactory(DataSource dataSource) throws Exception {
        SqlSessionFactoryBean sqlSessionFactory = new SqlSessionFactoryBean();

        // 1. 指定连接池
        sqlSessionFactory.setDataSource(dataSource);
        // 2. 指定MyBatis的配置文件
        Resource resource = new ClassPathResource("mybatis-config.xml");  // org.springframework.core.io.Resource
        sqlSessionFactory.setConfigLocation(resource);

        return sqlSessionFactory;
    }

    // 把mapper代理对象放到容器
    @Bean
    public MapperScannerConfigurer mapperScannerConfigurer() {
        MapperScannerConfigurer mapperScannerConfigurer = new MapperScannerConfigurer();
        mapperScannerConfigurer.setBasePackage("cn.edu.gdut.mapper");

        return mapperScannerConfigurer;
    }

}
