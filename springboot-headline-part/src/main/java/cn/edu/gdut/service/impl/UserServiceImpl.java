package cn.edu.gdut.service.impl;

import cn.edu.gdut.utils.JwtHelper;
import cn.edu.gdut.utils.MD5Util;
import cn.edu.gdut.utils.Result;
import cn.edu.gdut.utils.ResultCodeEnum;
import com.alibaba.druid.util.StringUtils;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import cn.edu.gdut.entity.User;
import cn.edu.gdut.service.UserService;
import cn.edu.gdut.mapper.UserMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;

/**
* @author coocg
* @description 针对表【news_user】的数据库操作Service实现
* @createDate 2026-01-14 14:34:26
*/
@Service
public class UserServiceImpl extends ServiceImpl<UserMapper, User>
    implements UserService{

    @Autowired
    private UserMapper userMapper;

    @Autowired
    private JwtHelper jwtHelper;

    /**
     * 登录
     * 1. 根据账号查询db
     * 2. 返回null，账号错
     * 3. 对比密码
     * 4. 成功-根据用户id生成token 装进result返回，失败-503
     * @param user
     * @return
     */
    @Override
    public Result login(User user) {
        // 根据账号查询DB
        LambdaQueryWrapper<User> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(User::getUsername, user.getUsername());
        User target = userMapper.selectOne(queryWrapper);

        // 返回null，账号错
        if (target == null){
            return Result.build(null, ResultCodeEnum.USERNAME_ERROR);
        }

        // 对比密码
        // 传进来的密码加密
        if (!StringUtils.isEmpty(user.getUserPwd()) && MD5Util.encrypt(user.getUserPwd()).equals(target.getUserPwd())){
            // 登录成功

            // 根据用户id生成token
            String token = jwtHelper.createToken(target.getUid().longValue());

            // 把token装入result
            Map data = new HashMap();
            data.put("token", token);

            return Result.ok(data);
        } else {
            return Result.build(null, ResultCodeEnum.PASSWORD_ERROR);
        }
    }

    /**
     * 根据token获取用户信息
     * 1. token是否在有效期，过期-504
     * 2. 根据token解析userId
     * 3. 根据userId查询用户数据
     * 4. 去掉密码，封装result返回
     * @param token
     * @return
     */
    @Override
    public Result getUserInfo(String token) {
        // 判断token是否在有效期
        if (jwtHelper.isExpiration(token)) {
            // 过期返回504
            return Result.build(null, ResultCodeEnum.NOTLOGIN);
        }

        // 根据token拿到userId
        int userId = jwtHelper.getUserId(token).intValue();

        // 根据userId查询用户数据
        User target = userMapper.selectById(userId);
        target.setUserPwd(null);

        // 封装到result里
        Map data = new HashMap();
        data.put("loginUser", target);

        return Result.ok(data);
    }

    /**
     * 检查账号是否可用
     * 1. 根据账号进行count查询
     * 2. 0-可用，>0-不可用
     * @param username 账号信息
     * @return
     */
    @Override
    public Result checkUserName(String username) {
        LambdaQueryWrapper<User> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(User::getUsername, username);

        int count = userMapper.selectCount(queryWrapper).intValue();
        if (count == 0) {
            return Result.ok(null);
        }
        return Result.build(null, ResultCodeEnum.USERNAME_USED);
    }

    /**
     * 用户注册
     * 1. 检查账号是否可用
     * 2. 密码加密
     * 3. 插入DB
     * @param user
     * @return
     */
    @Override
    public Result regist(User user) {
        // 检查账号是否可用
        LambdaQueryWrapper<User> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(User::getUsername, user.getUsername());

        int count = userMapper.selectCount(queryWrapper).intValue();
        if (count > 0) {
            return Result.build(null, ResultCodeEnum.USERNAME_USED);
        }

        // 账号可用，密码加密
        user.setUserPwd(MD5Util.encrypt(user.getUserPwd()));

        // 插入DB
        int row = userMapper.insert(user);

        return Result.ok(null);
    }
}




