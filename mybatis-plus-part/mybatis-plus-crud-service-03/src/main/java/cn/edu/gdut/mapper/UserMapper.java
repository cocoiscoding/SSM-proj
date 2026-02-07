package cn.edu.gdut.mapper;

import cn.edu.gdut.entity.User;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

@Mapper
public interface UserMapper extends BaseMapper<User> {

//    @Select("select * from user where age = #{age}")
    // 在自定义方法里用分页插件
    IPage<User> queryByAge(IPage<User> page, @Param("age") int age);
}
