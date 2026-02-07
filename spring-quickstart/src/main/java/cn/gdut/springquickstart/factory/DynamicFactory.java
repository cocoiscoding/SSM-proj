package cn.gdut.springquickstart.factory;

import cn.gdut.springquickstart.dao.UserDao;
import cn.gdut.springquickstart.dao.UserDaoImpl;

public class DynamicFactory {
    // 工厂实例方法
    public UserDao getUserDao() {
        return new UserDaoImpl();
    }
}
