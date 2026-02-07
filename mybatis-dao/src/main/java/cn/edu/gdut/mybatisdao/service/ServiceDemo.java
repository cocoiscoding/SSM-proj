package cn.edu.gdut.mybatisdao.service;

import cn.edu.gdut.mybatisdao.entity.Flower;
import cn.edu.gdut.mybatisdao.mapper.FlowerMapper;
import cn.edu.gdut.mybatisdao.mapper.FlowerMapperImpl;

import java.io.IOException;
import java.util.List;

public class ServiceDemo {
    public static void main(String[] args) throws IOException {
        // 手动创建dao层对象
        FlowerMapper mapper = new FlowerMapperImpl();

//        List<Flower> flowerList = mapper.findAll();
//        for (Flower f : flowerList) {
//            System.out.println(f);
//        }

        Flower flower = mapper.findById(5);
        System.out.println(flower);
    }
}
