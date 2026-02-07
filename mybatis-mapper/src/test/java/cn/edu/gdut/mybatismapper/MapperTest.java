package cn.edu.gdut.mybatismapper;

import cn.edu.gdut.mybatismapper.entity.Flower;
import cn.edu.gdut.mybatismapper.mapper.FlowerMapper;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.apache.ibatis.io.Resources;
import org.apache.ibatis.session.SqlSession;
import org.apache.ibatis.session.SqlSessionFactory;
import org.apache.ibatis.session.SqlSessionFactoryBuilder;
import org.junit.Test;

import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;

public class MapperTest {
    @Test
    public void test1() throws IOException {
        // 拿到配置文件的输入流
        InputStream resourceAsStream = Resources.getResourceAsStream("sqlMapConfig.xml");
        // 拿到工厂
        SqlSessionFactory sqlSessionFactory = new SqlSessionFactoryBuilder().build(resourceAsStream);
        // 拿到sqlsession
        SqlSession sqlSession = sqlSessionFactory.openSession();

        // 拿到mapper对象
        FlowerMapper mapper = sqlSession.getMapper(FlowerMapper.class);

        // 模拟一个flower类对象
        Flower flower = new Flower();
//        flower.setId(10);
//        flower.setFlower_name("薰衣草");
//        flower.setColor("蓝色");

        List<Flower> flowerList = mapper.findByCondition(flower);
        for (Flower f : flowerList) {
            System.out.println(f);
        }

        sqlSession.close();
        resourceAsStream.close();
    }

    @Test
    public void test2() throws IOException {
        // 拿到配置文件的输入流
        InputStream resourceAsStream = Resources.getResourceAsStream("sqlMapConfig.xml");
        // 拿到工厂
        SqlSessionFactory sqlSessionFactory = new SqlSessionFactoryBuilder().build(resourceAsStream);
        // 拿到sqlsession
        SqlSession sqlSession = sqlSessionFactory.openSession();

        // 拿到mapper对象
        FlowerMapper mapper = sqlSession.getMapper(FlowerMapper.class);

        // 模拟一个id列表
        List<Integer> ids = new ArrayList<>();
        ids.add(1);
        ids.add(2);
        ids.add(4);

        List<Flower> flowerList = mapper.findByIds(ids);
        for (Flower f : flowerList) {
            System.out.println(f);
        }

        sqlSession.close();
        resourceAsStream.close();
    }

    /**
     * 分页
     * @throws IOException
     */
    @Test
    public void test3() throws IOException {
        // 拿到配置文件的输入流
        InputStream resourceAsStream = Resources.getResourceAsStream("sqlMapConfig.xml");
        // 拿到工厂
        SqlSessionFactory sqlSessionFactory = new SqlSessionFactoryBuilder().build(resourceAsStream);
        // 拿到sqlsession
        SqlSession sqlSession = sqlSessionFactory.openSession();

        // 拿到mapper对象
        FlowerMapper mapper = sqlSession.getMapper(FlowerMapper.class);

        // 设置分页相关参数：当前页、每一页显示的条数
        PageHelper.startPage(3, 5);  // 当前第一页，每一页有4条数据

        List<Flower> flowerList = mapper.findAll();
//        for (Flower f : flowerList) {
//            System.out.println(f);
//        }

        // 获得与分页有关的参数
        PageInfo<Flower> pageInfo = new PageInfo<>(flowerList);
        System.out.println("当前页：" + pageInfo.getPageNum());
        System.out.println("每页显示条数：" + pageInfo.getPageSize());
        System.out.println("总条数：" + pageInfo.getTotal());
        System.out.println("总页数：" + pageInfo.getPages());
        System.out.println("上一页：" + pageInfo.getPrePage());
        System.out.println("下一页：" + pageInfo.getNextPage());
        System.out.println("是否是第一页：" + pageInfo.isIsFirstPage());
        System.out.println("是否是最后一页：" + pageInfo.isIsLastPage());

        sqlSession.close();
        resourceAsStream.close();
    }
}
