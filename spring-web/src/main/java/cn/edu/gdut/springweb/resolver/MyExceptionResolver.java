package cn.edu.gdut.springweb.resolver;

import cn.edu.gdut.springweb.exception.MyException;
import org.springframework.lang.Nullable;
import org.springframework.web.servlet.HandlerExceptionResolver;
import org.springframework.web.servlet.ModelAndView;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

public class MyExceptionResolver implements HandlerExceptionResolver {

    /**
     *
     * @param request
     * @param response
     * @param handler
     * @param ex 异常对象
     * @return 要跳转的视图
     */
    @Nullable
    @Override
    public ModelAndView resolveException(HttpServletRequest request, HttpServletResponse response, @Nullable Object handler, Exception ex) {
        ModelAndView modelAndView = new ModelAndView();

        if (ex instanceof ClassCastException) {
            modelAndView.addObject("info", "类转换异常");
        } else {
            modelAndView.addObject("info", "其他异常");
        }

        modelAndView.setViewName("error");

        return modelAndView;
    }
}
