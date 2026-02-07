package cn.edu.gdut.springweb.entity;

import java.util.Arrays;
import java.util.List;

public class VO {
    private List<User> userList;

    public List<User> getUserList() {
        return userList;
    }
    public void setUserList(List<User> userList) {
        this.userList = userList;
    }

    @Override
    public String toString() {
        return Arrays.toString(userList.toArray());
    }
}
