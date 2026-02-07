package cn.edu.gdut.mybatisdao.mapper;

import cn.edu.gdut.mybatisdao.entity.Flower;

import java.io.IOException;
import java.util.List;

public interface FlowerMapper {
    List<Flower> findAll() throws IOException;
    Flower findById(Integer flower_id) throws IOException;
}
