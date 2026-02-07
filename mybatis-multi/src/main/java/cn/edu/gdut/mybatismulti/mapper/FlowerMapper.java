package cn.edu.gdut.mybatismulti.mapper;

import cn.edu.gdut.mybatismulti.entity.Flower;

import java.util.List;

public interface FlowerMapper {
    List<Flower> findAll();
}
