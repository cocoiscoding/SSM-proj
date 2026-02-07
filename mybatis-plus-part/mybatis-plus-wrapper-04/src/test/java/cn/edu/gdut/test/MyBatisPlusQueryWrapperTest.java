package cn.edu.gdut.test;

import cn.edu.gdut.entity.User;
import cn.edu.gdut.mapper.UserMapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import org.junit.jupiter.api.Test;
import org.junit.platform.commons.util.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;
import java.util.Map;

@SpringBootTest
public class MyBatisPlusQueryWrapperTest {

    @Autowired
    private UserMapper userMapper;


    /**
     * 查询用户名包含a like，年龄在20到30之间，且邮箱不为null的用户信息
     */
    @Test
    public void test_01() {
        QueryWrapper<User> queryWrapper = new QueryWrapper<>();  // 创建QueryWrapper对象

        // 条件查询，动态调用QueryWrapper对象的方法
//        queryWrapper.like("name", "a");
//        queryWrapper.between("age", 20, 30);
//        queryWrapper.isNull("email");

        // 可以简化链式调用
        queryWrapper.like("name", "a").between("age", 20, 30).isNotNull("email");
        // 相当于SQL：select * from user where name like '%a%' and age >= 20 and age <= 30 and email is not null

        List<User> userList = userMapper.selectList(queryWrapper);
        userList.forEach(System.out::println);
    }

    /**
     * 按年龄降序查询用户，如果年龄相同则按id升序排列
     */
    @Test
    public void test_02() {
        QueryWrapper<User> queryWrapper = new QueryWrapper<>();
        queryWrapper.orderByDesc("age").orderByAsc("id");
        // 相当于SQL：order by age desc, id asc

        List<User> userList = userMapper.selectList(queryWrapper);
        userList.forEach(System.out::println);
    }

    /**
     * 删除email为空的用户
     */
    @Test
    public void test_03() {
        QueryWrapper<User> queryWrapper = new QueryWrapper<>();
        queryWrapper.isNull("email");
        // 相当于SQL：delete from user where email is null

        int rows = userMapper.delete(queryWrapper);
        System.out.println(rows);
    }

    /**
     * 将年龄大于20并且用户名中包含有a或邮箱为null的用户信息修改
     */
    @Test
    public void test_04() {
        QueryWrapper<User> queryWrapper = new QueryWrapper<>();
        queryWrapper.gt("age", 20).like("name", "a").or().isNull("email");

        User user = new User();
        user.setAge(99);
        user.setEmail("user@mail2.gdut.edu.cn");

        int rows = userMapper.update(user, queryWrapper);
        System.out.println(rows);
    }

    /**
     * 查询用户信息的name和age字段
     */
    @Test
    public void test_05() {
        QueryWrapper<User> queryWrapper = new QueryWrapper<>();
        // ……可以在这里写查询条件……
        queryWrapper.select("name", "age");

        // 这样你查出来的其实是user对象，除了要求的这两列，其他属性也在
//        List<User> userList = userMapper.selectList(queryWrapper);
//        userList.forEach(System.out::println);

        // 如果只查这两个
        // selectMaps()返回Map集合列表，通常配合queryWrapper.select()使用，避免User对象中没有被查询到的列值为null
        List<Map<String, Object>> userList = userMapper.selectMaps(queryWrapper);
        userList.forEach(System.out::println);
    }

    /**
     * 当name不为null拼接等于, age > 1 拼接等于判断
     */
    @Test
    public void test_06() {
        String name = "xiaoguo";
        Integer age = 19;

        QueryWrapper<User> queryWrapper = new QueryWrapper<>();

        queryWrapper.eq(StringUtils.isNotBlank(name), "name", name);
        queryWrapper.eq(age != null && age > 18,  "age", age);

//        if (StringUtils.isNotBlank(name)) {
//            queryWrapper.eq("name", name);
//        }
//
//        if (age != null && age > 18) {
//            queryWrapper.eq("age", age);
//        }
//
//        List<User> userList = userMapper.selectList(queryWrapper);
//        userList.forEach(System.out::println);
    }
}
