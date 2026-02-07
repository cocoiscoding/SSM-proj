package cn.edu.gdut.test;

import cn.edu.gdut.entity.User;
import cn.edu.gdut.mapper.UserMapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
public class MyBatisPlusUpdateWrapperTest {
    @Autowired
    private UserMapper userMapper;

    /**
     * 将年龄大于20并且用户名中包含有a或邮箱为null的用户信息修改
     */
    @Test
    public void test_01() {
        UpdateWrapper<User> updateWrapper = new UpdateWrapper<>();  // 创建UpdateWrapper对象
        updateWrapper.gt("age", 20).like("name", "a").or().isNull("email")
                .set("age", 99).set("email", "user@mail2.gdut.edu.cn");
        userMapper.update(updateWrapper);


//        QueryWrapper<User> queryWrapper = new QueryWrapper<>();
//        queryWrapper.gt("age", 20).like("name", "a").or().isNull("email");
//
//        User user = new User();
//        user.setAge(99);
//        user.setEmail("user@mail2.gdut.edu.cn");
//
//        int rows = userMapper.update(user, queryWrapper);
//        System.out.println(rows);
    }
}
