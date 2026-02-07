package cn.gdut.springquickstart.dao;

import cn.gdut.springquickstart.entity.User;

import java.util.List;
import java.util.Map;
import java.util.Properties;

public class UserDaoImpl implements UserDao {

    private List<String> strList;
    private Map<String, User> userMap;
    private Properties prop;

    public void setStrList(List<String> strList) {
        this.strList = strList;
    }

    public void setUserMap(Map<String, User> userMap) {
        this.userMap = userMap;
    }

    public void setProp(Properties prop) {
        this.prop = prop;
    }

    private String username;
    private int age;

    public void setUsername(String username) {
        this.username = username;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public UserDaoImpl() {
        System.out.println("UserDaoImpl创建……");
    }

    @Override
    public void save() {
//        System.out.println(username + " -----> " + age);

        System.out.println(strList);
        System.out.println(userMap);
        System.out.println(prop);

        System.out.println("save running.....");
    }

    public void destroy() {
        System.out.println("销毁方法////");
    }


}
