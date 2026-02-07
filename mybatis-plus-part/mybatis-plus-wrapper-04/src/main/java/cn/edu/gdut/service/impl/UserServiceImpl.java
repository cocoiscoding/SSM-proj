package cn.edu.gdut.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import cn.edu.gdut.entity.User;
import cn.edu.gdut.service.UserService;
import cn.edu.gdut.mapper.UserMapper;
import org.springframework.stereotype.Service;

/**
* @author coocg
* @description 针对表【user】的数据库操作Service实现
* @createDate 2026-01-14 11:13:53
*/
@Service
public class UserServiceImpl extends ServiceImpl<UserMapper, User>
    implements UserService{

}




