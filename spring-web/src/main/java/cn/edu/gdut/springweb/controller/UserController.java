package cn.edu.gdut.springweb.controller;

import cn.edu.gdut.springweb.entity.User;
import cn.edu.gdut.springweb.entity.VO;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.ModelAndView;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.File;
import java.io.IOException;
import java.util.Arrays;
import java.util.Date;
import java.util.List;

@Controller
public class UserController {
    @RequestMapping(value = "/quick", method = RequestMethod.GET)
    public String save() {
        System.out.println("Controller save running...");
        return "success";
    }

    @GetMapping("/form")
    public String form() {
        return "form";
    }

    @RequestMapping("/mav1")
    public ModelAndView show1() {
        ModelAndView mav = new ModelAndView();
        mav.addObject("username", "xiaoGuo");
        mav.setViewName("success");
        return mav;
    }

    @RequestMapping("/mav2")
    public ModelAndView show2(ModelAndView mav) {
        mav.addObject("username", "xiaoGuo");
        mav.setViewName("success");
        return mav;
    }

    @RequestMapping("/mav3")
    public String show3(Model model) {
        model.addAttribute("username", "xiaoGuo");
        return "success";
    }

    @RequestMapping("/mav4")
    public String show4(HttpServletRequest request) {
        request.setAttribute("username", "xiaoGuo");
        return "success";
    }

    @RequestMapping("/quick1")
    public void quick1(HttpServletResponse response) throws IOException {
        response.getWriter().println("hello world");
    }

    @RequestMapping("/quick2")
    @ResponseBody
    public String quick2() throws IOException {
        return "hello world";
    }

    @RequestMapping("/quick3")
    @ResponseBody
    public String quick3() throws IOException {
        return "{\"username\":\"xiaoGuo\"}";
    }

    @RequestMapping("/quick4")
    @ResponseBody
    public String quick4() throws IOException {
        User user = new User();
        user.setUsername("xiaoGuo");
        user.setAge(24);

        // 对象 --> json格式字符串
        ObjectMapper mapper = new ObjectMapper();
        String json = mapper.writeValueAsString(user);
        return json;
    }

    @RequestMapping(value = "/quick5")
    @ResponseBody
    public User quick5() throws IOException {
        User user = new User();
        user.setUsername("xiaoGuo");
        user.setAge(24);

        return user;  // 返回java对象
    }

    @RequestMapping("/getparam1")
    @ResponseBody
    public void getParam1(String username, int age) {
        System.out.println(username);
        System.out.println(age);
    }

    @RequestMapping("/getparam2")
    @ResponseBody
    public void getParam2(User user) {
        System.out.println(user);
    }

    @RequestMapping("/getparam3")
    @ResponseBody
    public void getParam3(String[] strs) {
        System.out.println(Arrays.toString(strs));
    }

    @RequestMapping("/getparam4")
    @ResponseBody
    public void getParam4(VO vo) throws IOException {
        System.out.println(vo);
    }

    @RequestMapping("/getparam5")
    @ResponseBody
    public void getParam5(@RequestParam("username") String un) {
        System.out.println(un);
    }

    @RequestMapping("/getRestful1/{username}")
    @ResponseBody
    public void getRestful1(@PathVariable("username") String name) {
        System.out.println(name);
    }

    @RequestMapping("/convertDate")
    @ResponseBody
    public void convertDate(@RequestParam("date") Date date) {
        System.out.println(date);
    }

    @RequestMapping("/getServlet")
    @ResponseBody
    public void getServlet(HttpServletRequest request, HttpServletResponse response, HttpSession session) {
        System.out.println(request);
        System.out.println(response);
        System.out.println(session);
    }

    @RequestMapping("/getRequestHead")
    @ResponseBody
    public void getRequestHead(@RequestHeader(value="User-Agent", required = false) String user_agent) {
        System.out.println("=============== " + user_agent);
    }

    @RequestMapping("/getCookie")
    @ResponseBody
    public void getCookie(@CookieValue(value = "JSESSIONID") String jsessionid) {
        System.out.println("================ " + jsessionid);
    }

    @GetMapping("/uploadPage")
    public String upload() {
        return "upload";
    }

    @RequestMapping("/uploadFile")
    @ResponseBody
    public void uploadFile(String username, MultipartFile uploadFile) throws IOException {
        System.out.println(username);
        System.out.println(uploadFile);

        if  (!uploadFile.isEmpty()) {
            String filename =  uploadFile.getOriginalFilename();  // 获得文件名称
            uploadFile.transferTo(new File("D:\\Postgraduate\\e-resource\\java-prj\\ssm-prj\\spring-web\\src\\main\\java\\cn\\edu\\gdut\\springweb\\file\\" + filename));
        }
    }

    @RequestMapping("/uploadMultiFile")
    @ResponseBody
    public void uploadMultiFile(MultipartFile[] uploadFiles) throws IOException {
        for  (MultipartFile file : uploadFiles) {
            file.transferTo(new File("D:\\Postgraduate\\e-resource\\java-prj\\ssm-prj\\spring-web\\src\\main\\java\\cn\\edu\\gdut\\springweb\\file\\" + file.getOriginalFilename()));
        }
    }

}
