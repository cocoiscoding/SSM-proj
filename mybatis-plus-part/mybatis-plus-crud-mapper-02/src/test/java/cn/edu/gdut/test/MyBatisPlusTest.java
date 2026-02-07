package cn.edu.gdut.test;

import cn.edu.gdut.entity.User;
import cn.edu.gdut.mapper.UserMapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;

@SpringBootTest
public class MyBatisPlusTest {
    @Autowired
    private UserMapper userMapper;

    @Test
    public void testSelectAll() {
        List<User> userList = userMapper.selectList(null);
        userList.forEach(System.out::println);
    }

    @Test
    public void testSelectById() {
        User user = userMapper.selectById(1);  // 根据id查询
        System.out.println(user);
    }

    @Test
    public void testInsert(){
        User xiaoGuo =  new User();
        xiaoGuo.setId(6L);
        xiaoGuo.setName("xiaoGuo");
        xiaoGuo.setAge(24);
        xiaoGuo.setEmail("wessyg@163.com");

        int row = userMapper.insert(xiaoGuo);  // 插入
        System.out.println(row);
    }

    @Test
    public void testUpdate(){
        User user = new User();
        user.setId(6L);
        user.setName("Coco");
        user.setEmail("coco@yys.com");
        int row = userMapper.updateById(user);
        System.out.println(row);
    }

    @Test
    public void testDelete(){
        int row = userMapper.deleteById(6L);
        System.out.println(row);
    }
}
