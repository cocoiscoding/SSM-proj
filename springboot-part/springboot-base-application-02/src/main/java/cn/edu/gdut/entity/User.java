package cn.edu.gdut.entity;

import lombok.Data;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

import java.util.List;

/**
 * 读取properties/yml文件的方式：
 * 1. @Value("${xxx}") 但只能读取单个值，不可以读集合
 * 2. @ConfigurationProperties(prefix = "通用前缀") 批量读取配置，要求【属性名=最后一个key值】
 */

@Data
@Component
@ConfigurationProperties(prefix = "xiaoguo.user")
public class User {
//    @Value("${zwf.user.username}")
    private String username;

//    @Value("${zwf.user.password}")
    private String password;

//    @Value("${zwf.user.roles}")  // 会报错，@Value只能读单个值，不能读集合
    private List<String> roles;
}
