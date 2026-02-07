package cn.edu.gdut.test;

import cn.edu.gdut.entity.User;
import cn.edu.gdut.mapper.UserMapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;

@SpringBootTest
public class MyBatisPlusTest {

    @Autowired
    private UserMapper userMapper;

    @Test
    public void testPage() {
        // 第一个参数要放一个IPage，但它是个接口，所以我们放实现类的对象
        Page<User> page = new Page<>(1, 10);  // 第几页、每页几条数据
        userMapper.selectPage(page, null);  // 分页查询结果也会封装到page里

        // 直接从page对象里取数据就行
        long current = page.getCurrent();  // 页码
        long size = page.getSize();  // 每页多少条数据
        List<User> records = page.getRecords();  // 当前页的数据
        long total = page.getTotal();  // 总条数

        System.out.println(current);
        System.out.println(size);
        System.out.println(total);
        records.forEach(System.out::println);
    }

    @Test
    public void testMyPage() {
        Page<User> page = new Page<>(1, 10);
        userMapper.queryByAge(page, 24);

        List<User> records = page.getRecords();  // 当前页的数据
        records.forEach(System.out::println);
    }

}
