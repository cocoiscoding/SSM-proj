package cn.gdut.springquickstart.service;

import cn.gdut.springquickstart.dao.UserDao;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class UserServiceImpl implements UserService {
    private UserDao dao;
//    public void setDao(UserDao dao) {
//        this.dao = dao;
//    }


    public UserServiceImpl() {
    }

    public UserServiceImpl(UserDao dao) {
        this.dao = dao;
    }

    @Override
    public void save() {
        dao.save();
    }
}
