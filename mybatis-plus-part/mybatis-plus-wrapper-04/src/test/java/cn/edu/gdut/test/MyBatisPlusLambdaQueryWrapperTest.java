package cn.edu.gdut.test;

import cn.edu.gdut.entity.User;
import cn.edu.gdut.mapper.UserMapper;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;

@SpringBootTest
public class MyBatisPlusLambdaQueryWrapperTest {
    @Autowired
    private UserMapper userMapper;

    @Test
    public void test_01() throws Exception{
//        QueryWrapper<User> queryWrapper = new QueryWrapper<>();
//        queryWrapper.like("name", "a").between("age", 20, 30).isNotNull("email");

        LambdaQueryWrapper<User> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.like(User::getName,"a").between(User::getAge,20,30).isNotNull(User::getEmail);

        List<User> userList = userMapper.selectList(queryWrapper);
        userList.forEach(System.out::println);
    }
}
