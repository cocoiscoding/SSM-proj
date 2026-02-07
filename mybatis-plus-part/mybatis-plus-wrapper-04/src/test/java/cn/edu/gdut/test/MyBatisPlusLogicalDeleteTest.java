package cn.edu.gdut.test;

import cn.edu.gdut.entity.User;
import cn.edu.gdut.mapper.UserMapper;
import cn.edu.gdut.service.UserService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
public class MyBatisPlusLogicalDeleteTest {
    @Autowired
    private UserMapper userMapper;

    @Autowired
    private UserService userService;

    @Test
    public void logicalDeleteTest(){
        userMapper.deleteById(2);
    }

    @Test
    public void selectAllTest(){
        userMapper.selectList(null).forEach(System.out::println);
    }

    //演示乐观锁生效场景
    @Test
    public void testOptimisticLocker(){
        //步骤1: 先查询,在更新 获取version数据
        //同时查询两条,但是version唯一,最后更新的失败
        User user  = userMapper.selectById(5);
        User user1  = userMapper.selectById(5);

        user.setAge(20);
        user1.setAge(30);

        userMapper.updateById(user);
        //乐观锁生效,失败!
        userMapper.updateById(user1);
    }

    @Test
    public void testBlockAttack(){
        User user = new User();
        user.setName("custom_name");
        user.setEmail("xxx@mail.com");
        // Caused by: com.baomidou.mybatisplus.core.exceptions.MybatisPlusException: Prohibition of table update operation
        // 全局更新,报错
//        userService.saveOrUpdate(user,null);
        // 删库跑路
        userMapper.delete(null);
    }
}
