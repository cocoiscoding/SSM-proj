package cn.edu.gdut.mapper;
import java.util.List;
import org.apache.ibatis.annotations.Param;
import java.util.Collection;

import cn.edu.gdut.entity.User;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;

/**
* @author coocg
* @description 针对表【user】的数据库操作Mapper
* @createDate 2026-01-14 11:13:53
* @Entity cn.edu.gdut.entity.User
*/
public interface UserMapper extends BaseMapper<User> {
    // 批量插入
    int insertBatch(@Param("userCollection") Collection<User> userCollection);

    // 查询
    List<User> selectByNameAndAge(@Param("name") String name, @Param("age") Integer age);
}




