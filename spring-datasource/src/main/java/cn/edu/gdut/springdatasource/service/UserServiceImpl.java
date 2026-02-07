package cn.edu.gdut.springdatasource.service;

import cn.edu.gdut.springdatasource.dao.UserDao;
import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;
import jakarta.annotation.Resource;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;

// <bean id="userService" class="cn.edu.gdut.springdatasource.service.UserServiceImpl"/>
//@Component("userService")
@Service("userService")
@Scope("prototype")
//@Scope("singleton")
public class UserServiceImpl implements UserService{
    @Value("${jdbc.driver}")
    private String driver;

    // <property name="userDao" ref="userDao"/>
//    @Autowired  // 按照数据类型从Spring容器中匹配
//    @Qualifier("userDao")  // 按照名称依赖注入，一定要和@Autowired一起用
    @Resource(name="userDao")
    private UserDao userDao;

//    public void setUserDao(UserDao userDao) {
//        this.userDao = userDao;
//    }

    @Override
    public void save() {
        System.out.println("UserServiceImpl::save()");
        System.out.println(driver);
        userDao.save();
    }

    @PostConstruct
    public void init() {
        System.out.println("Service Bean initialization...");
    }

    @PreDestroy
    public void destroy() {
        System.out.println("Service Bean destroy...");
    }
}
