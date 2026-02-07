package cn.edu.gdut.mybatisdao.mapper;

import cn.edu.gdut.mybatisdao.entity.Flower;
import org.apache.ibatis.io.Resources;
import org.apache.ibatis.session.SqlSession;
import org.apache.ibatis.session.SqlSessionFactory;
import org.apache.ibatis.session.SqlSessionFactoryBuilder;

import java.io.IOException;
import java.io.InputStream;
import java.util.List;

public class FlowerMapperImpl implements FlowerMapper{
    @Override
    public List<Flower> findAll() throws IOException {
        // 拿到配置文件的输入流
        InputStream resourceAsStream = Resources.getResourceAsStream("sqlMapConfig.xml");
        // 拿到工厂
        SqlSessionFactory sqlSessionFactory = new SqlSessionFactoryBuilder().build(resourceAsStream);
        // 拿到sqlsession
        SqlSession sqlSession = sqlSessionFactory.openSession();

        // 拿到mapper对象
        FlowerMapper mapper = sqlSession.getMapper(FlowerMapper.class);
        List<Flower> flowerList = mapper.findAll();  // 调用mapper里的方法

        // 释放资源
        sqlSession.close();
        resourceAsStream.close();

        return flowerList;
    }

    @Override
    public Flower findById(Integer flower_id) throws IOException {
        // 拿到配置文件的输入流
        InputStream resourceAsStream = Resources.getResourceAsStream("sqlMapConfig.xml");
        // 拿到工厂
        SqlSessionFactory sqlSessionFactory = new SqlSessionFactoryBuilder().build(resourceAsStream);
        // 拿到sqlsession
        SqlSession sqlSession = sqlSessionFactory.openSession();

        // 拿到mapper对象
        FlowerMapper mapper = sqlSession.getMapper(FlowerMapper.class);
        Flower flower = mapper.findById(flower_id);

        sqlSession.close();
        resourceAsStream.close();

        return flower;
    }
}
