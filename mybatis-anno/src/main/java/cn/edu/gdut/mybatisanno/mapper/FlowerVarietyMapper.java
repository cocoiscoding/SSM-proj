package cn.edu.gdut.mybatisanno.mapper;

import cn.edu.gdut.mybatisanno.entity.Flower;
import cn.edu.gdut.mybatisanno.entity.FlowerVariety;
import org.apache.ibatis.annotations.Many;
import org.apache.ibatis.annotations.Result;
import org.apache.ibatis.annotations.Results;
import org.apache.ibatis.annotations.Select;

import java.util.List;

public interface FlowerVarietyMapper {
    @Select("select * from flower_varieties where flower_id = #{flowerId}")
    List<FlowerVariety> findByFlowerId(int flowerId);
}
