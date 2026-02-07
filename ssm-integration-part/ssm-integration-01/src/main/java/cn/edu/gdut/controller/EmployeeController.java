package cn.edu.gdut.controller;

import cn.edu.gdut.entity.Employee;
import cn.edu.gdut.service.EmployeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController  // 返回的是json数据，相当于@Controller + @ResponseBody
@RequestMapping("/emp")
public class EmployeeController {

    @Autowired
    private EmployeeService employeeService;

    @GetMapping("/find")
    public List<Employee> find(){
        return employeeService.findAll();
    }
}
