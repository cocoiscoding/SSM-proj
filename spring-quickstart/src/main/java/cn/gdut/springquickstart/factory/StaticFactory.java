package cn.gdut.springquickstart.factory;

import cn.gdut.springquickstart.dao.UserDao;
import cn.gdut.springquickstart.dao.UserDaoImpl;

public class StaticFactory {
    // 工厂静态方法
    public static UserDao getUserDao() {
        return new UserDaoImpl();
    }
}
