package cn.edu.gdut.mybatisanno.mapper;

import cn.edu.gdut.mybatisanno.entity.Flower;
import cn.edu.gdut.mybatisanno.entity.FlowerInfo;
import cn.edu.gdut.mybatisanno.entity.FlowerVariety;
import org.apache.ibatis.annotations.*;

import java.util.List;

public interface FlowerInfoMapper {

//    @Select("select * from flowers f, flower_info fi where f.id = fi.flower_id")
//    @Results({
//            @Result(column = "id", property = "id"),
//            @Result(column = "scientific_name", property = "scientific_name"),
//            @Result(column = "family", property = "family"),
//            @Result(column = "genus", property = "genus"),
//            @Result(column = "native_region", property = "native_region"),
//            @Result(column = "conservation_status", property = "conservation_status"),
//            @Result(column = "height_cm", property = "height_cm"),
//
//            @Result(column = "flower_id", property = "flower.id"),
//            @Result(column = "flower_name", property = "flower.flower_name"),
//            @Result(column = "color", property = "flower.color"),
//            @Result(column = "bloom_season", property = "flower.bloom_season"),
//            @Result(column = "meaning", property = "flower.meaning"),
//            @Result(column = "environment", property = "flower.environment"),
//            @Result(column = "main_use", property = "flower.main_use")
//    })
//    List<FlowerInfo> findAll();

    @Select("select * from flower_info")
    @Results({
            @Result(column = "id", property = "id"),
            @Result(column = "scientific_name", property = "scientific_name"),
            @Result(column = "family", property = "family"),
            @Result(column = "genus", property = "genus"),
            @Result(column = "native_region", property = "native_region"),
            @Result(column = "conservation_status", property = "conservation_status"),
            @Result(column = "height_cm", property = "height_cm"),

            @Result(
                    column = "flower_id",  // 根据哪个字段查询Flower的数据，也就是flower_id
                    property = "flower",  // 要封装的属性名称（在FlowerInfo实体类里）
                    javaType = Flower.class,  // 要封装的实体类
                    one = @One(
                            // 表示查询哪个接口的哪个方法获得数据，全名称
                            select = "cn.edu.gdut.mybatisanno.mapper.FlowerMapper.findOne"
                    )
            )
    })
    List<FlowerInfo> findAll();
}
