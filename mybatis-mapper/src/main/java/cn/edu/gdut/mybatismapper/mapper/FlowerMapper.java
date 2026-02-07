package cn.edu.gdut.mybatismapper.mapper;

import cn.edu.gdut.mybatismapper.entity.Flower;

import java.util.List;

public interface FlowerMapper {
    List<Flower> findByCondition(Flower flower);  // 条件查询

    List<Flower> findByIds(List<Integer> ids);  // foreach查询

    List<Flower> findAll();  // 查询全部
}
