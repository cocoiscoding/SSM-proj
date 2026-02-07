package cn.edu.gdut.springweb.web;

import cn.edu.gdut.springweb.service.UserService;
import org.springframework.context.ApplicationContext;
//import org.springframework.context.support.ClassPathXmlApplicationContext;

import javax.servlet.ServletContext;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

public class UserServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
//        ApplicationContext ctx = new ClassPathXmlApplicationContext("applicationContext.xml");
//
        ServletContext servletContext = this.getServletContext();
        ApplicationContext ctx = (ApplicationContext) servletContext.getAttribute("ctx");
//        ApplicationContext ctx = WebApplicationContextUtils.getWebApplicationContext(servletContext);
        System.out.println("spring容器创建完毕");

        UserService service = ctx.getBean("userService", UserService.class);
        service.save();
    }
}
