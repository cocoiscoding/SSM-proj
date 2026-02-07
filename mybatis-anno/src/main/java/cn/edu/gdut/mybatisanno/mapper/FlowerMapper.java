package cn.edu.gdut.mybatisanno.mapper;

import cn.edu.gdut.mybatisanno.entity.Flower;
import org.apache.ibatis.annotations.*;

import java.util.List;

public interface FlowerMapper {
//    @Insert("insert into flowers values (\n" +
//            "                                         (select max(id)+1 from flowers f),\n" +
//            "                                         #{flower_name},\n" +
//            "                                         #{color},\n" +
//            "                                         #{bloom_season},\n" +
//            "                                         #{meaning},\n" +
//            "                                         #{environment},\n" +
//            "                                         #{main_use}\n" +
//            "                                        )")
    void save(Flower flower);

//    @Update("update flowers set color = #{color},\n" +
//            "                                bloom_season = #{bloom_season},\n" +
//            "                                meaning = #{meaning},\n" +
//            "                                environment = #{environment},\n" +
//            "                                main_use = #{main_use}\n" +
//            "        WHERE flower_name = #{flower_name}")
    void update(Flower flower);

//    @Delete("delete from flowers where id=#{id}")
    void delete(int id);

//    @Select("select * from flowers")
    List<Flower> findAll();

//    @Select("select * from flowers where id=#{id}")
    Flower findOne(int id);

    // 这里没有忍者小鸟，因为在mapper.xml没做映射，但是用了@Select注解，所以也是ok！
    @Select("select * from flowers")
    @Results({
            @Result(column = "id", property = "id"),
            @Result(column = "flower_name", property = "flower_name"),
            @Result(column = "color", property = "color"),
            @Result(column = "bloom_season", property = "bloom_season"),
            @Result(column = "meaning", property = "meaning"),
            @Result(column = "environment", property = "environment"),
            @Result(column = "main_use", property = "main_use"),

            @Result(
                    column = "id",
                    property = "flowerVarietyList",
                    javaType = List.class,
                    many = @Many(
                            select = "cn.edu.gdut.mybatisanno.mapper.FlowerVarietyMapper.findByFlowerId"
                    )
            )
    })
    List<Flower> findFlowerVariaties();
}
