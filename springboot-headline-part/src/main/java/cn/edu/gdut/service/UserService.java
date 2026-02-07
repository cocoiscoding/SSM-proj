package cn.edu.gdut.service;

import cn.edu.gdut.entity.User;
import cn.edu.gdut.utils.Result;
import com.baomidou.mybatisplus.extension.service.IService;

/**
* @author coocg
* @description 针对表【news_user】的数据库操作Service
* @createDate 2026-01-14 14:34:26
*/
public interface UserService extends IService<User> {

    /**
     * 登录
     * @param user
     * @return
     */
    Result login(User user);

    /**
     * 根据token获取用户数据
     * @param token
     * @return
     */
    Result getUserInfo(String token);

    /**
     * 检查账号是否可用
     * @param username 账号信息
     * @return
     */
    Result checkUserName(String username);

    /**
     * 用户注册
     * @param user
     * @return
     */
    Result regist(User user);
}
