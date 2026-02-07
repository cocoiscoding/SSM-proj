package cn.edu.gdut.interceptors;

import cn.edu.gdut.utils.JwtHelper;
import cn.edu.gdut.utils.Result;
import cn.edu.gdut.utils.ResultCodeEnum;
import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;

/**
 * 登录保护拦截器
 * 检查请求头中是否包含有效token
 * 有 + 有效 --- 放行
 * 无 / 无效 --- 返回504
 */
@Component
public class LoginProtectedInterceptor implements HandlerInterceptor {
    @Autowired
    private JwtHelper jwtHelper;

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {
        String token = request.getHeader("token");
        if (token != null && !jwtHelper.isExpiration(token)) {
            return true;  // 有效放行
        }

        // 无效，返回504的json
        Result result = Result.build(null, ResultCodeEnum.NOTLOGIN);
        // Java对象转json字符串
        ObjectMapper objectMapper = new ObjectMapper();
        String json = objectMapper.writeValueAsString(result);
        response.getWriter().write(json);  // 写进response

        return false;
    }
}
