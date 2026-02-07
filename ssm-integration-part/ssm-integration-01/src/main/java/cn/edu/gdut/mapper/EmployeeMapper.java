package cn.edu.gdut.mapper;

import cn.edu.gdut.entity.Employee;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface EmployeeMapper {
    // 查询全部员工信息（不分页）
    List<Employee> queryList();
}
