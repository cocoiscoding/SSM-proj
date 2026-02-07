package cn.edu.gdut.mybatismulti;

import cn.edu.gdut.mybatismulti.entity.Flower;
import cn.edu.gdut.mybatismulti.entity.FlowerInfo;
import cn.edu.gdut.mybatismulti.mapper.FlowerInfoMapper;
import cn.edu.gdut.mybatismulti.mapper.FlowerMapper;
import org.apache.ibatis.io.Resources;
import org.apache.ibatis.session.SqlSession;
import org.apache.ibatis.session.SqlSessionFactory;
import org.apache.ibatis.session.SqlSessionFactoryBuilder;
import org.junit.Test;

import java.io.IOException;
import java.io.InputStream;
import java.util.List;

public class MyBatisTest {
    @Test
    public void test() throws IOException {
        InputStream inputStream = Resources.getResourceAsStream("sqlMapConfig.xml");
        SqlSessionFactory sqlSessionFactory = new SqlSessionFactoryBuilder().build(inputStream);
        SqlSession sqlSession = sqlSessionFactory.openSession();

        FlowerInfoMapper fim = sqlSession.getMapper(FlowerInfoMapper.class);
        List<FlowerInfo> flowerList = fim.findAll();
        for  (FlowerInfo f : flowerList) {
            System.out.println(f);
        }
        sqlSession.close();
        inputStream.close();
    }

    @Test
    public void test1() throws IOException {
        InputStream inputStream = Resources.getResourceAsStream("sqlMapConfig.xml");
        SqlSessionFactory sqlSessionFactory = new SqlSessionFactoryBuilder().build(inputStream);
        SqlSession sqlSession = sqlSessionFactory.openSession();

        FlowerMapper fim = sqlSession.getMapper(FlowerMapper.class);
        List<Flower>  flowerList = fim.findAll();
        for (Flower f : flowerList) {
            System.out.println(f);
        }

        sqlSession.close();
        inputStream.close();
    }
}
