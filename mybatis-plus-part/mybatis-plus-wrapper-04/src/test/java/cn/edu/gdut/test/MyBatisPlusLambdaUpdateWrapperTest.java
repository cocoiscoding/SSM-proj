package cn.edu.gdut.test;

import cn.edu.gdut.entity.User;
import cn.edu.gdut.mapper.UserMapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
public class MyBatisPlusLambdaUpdateWrapperTest {
    @Autowired
    private UserMapper userMapper;

    @Test
    public void test() {
//        UpdateWrapper<User> updateWrapper = new UpdateWrapper<>();
//        updateWrapper.gt("age", 20).like("name", "a").or().isNull("email")
//                .set("age", 99).set("email", "user@mail2.gdut.edu.cn");

        LambdaUpdateWrapper<User> updateWrapper = new LambdaUpdateWrapper<>();
        updateWrapper.gt(User::getAge, 20).like(User::getName, "a").or().isNull(User::getEmail)
                .set(User::getAge, 99).set(User::getEmail, "user@mail2.gdut.edu.cn");

    }
}
