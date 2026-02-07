package cn.edu.gdut.config;

import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.*;

/**
 * 控制层配置类：Controller、SpringMVC
 * 1. Controller
 * 2. 全局异常处理
 * 3. handlerMapping、handlerAdapter
 * 4. 静态资源处理
 * 5. jsp要配视图解析器的前后缀
 * 6. json转换器
 * 7. 拦截器……
 */
@Configuration  // 表明它是个配置类
@ComponentScan({"cn.edu.gdut.controller", "cn.edu.gdut.exceptionHandler"})  // 配置controller（这里多了一个异常的处理）
@EnableWebMvc  // 搞定 handlerMapping、handlerAdapter、json转换器
public class WebMVCJavaConfig implements WebMvcConfigurer {
    /**
     * 实现 WebMvcConfigurer 接口就可以配置！
     */

    // 静态资源处理
    @Override
    public void configureDefaultServletHandling(DefaultServletHandlerConfigurer configurer) {
        configurer.enable();  // 开启就好了
    }

    // 视图解析器，就是配置前后缀！
    @Override
    public void configureViewResolvers(ViewResolverRegistry registry) {
        registry.jsp("/WEB-INF/views/", ".jsp");
    }

    // 拦截器
    @Override
    public void addInterceptors(InterceptorRegistry registry) {
//        registry.addInterceptor(new xxx()).addPathPatterns().excludePathPatterns()
    }
}
