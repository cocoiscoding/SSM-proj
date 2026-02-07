package cn.edu.gdut.mybatisanno;

import cn.edu.gdut.mybatisanno.entity.Flower;
import cn.edu.gdut.mybatisanno.entity.FlowerInfo;
import cn.edu.gdut.mybatisanno.mapper.FlowerInfoMapper;
import cn.edu.gdut.mybatisanno.mapper.FlowerMapper;
import cn.edu.gdut.mybatisanno.mapper.FlowerVarietyMapper;
import org.apache.ibatis.io.Resources;
import org.apache.ibatis.session.SqlSession;
import org.apache.ibatis.session.SqlSessionFactory;
import org.apache.ibatis.session.SqlSessionFactoryBuilder;
import org.junit.Before;
import org.junit.Test;

import java.io.InputStream;
import java.util.List;

public class MyBatisTest {
    private FlowerMapper flowerMapper;
//    private FlowerInfoMapper flowerInfoMapper;

    @Before
    public void setUp() throws Exception {
        // 读取配置文件
        InputStream inputStream = Resources.getResourceAsStream("sqlMapConfig.xml");
        // 拿到sql session工厂对象
        SqlSessionFactory sqlSessionFactory = new SqlSessionFactoryBuilder().build(inputStream);
        // 拿到sql session对象
        SqlSession sqlSession = sqlSessionFactory.openSession(true);
        // 拿到Mapper
        flowerMapper = sqlSession.getMapper(FlowerMapper.class);
//        flowerInfoMapper = sqlSession.getMapper(FlowerInfoMapper.class);
    }

    @Test
    public void testFindAll() {
        List<Flower> flowerList = flowerMapper.findFlowerVariaties();
        for (Flower f : flowerList) {
            System.out.println(f);
        }
    }

//    @Test
//    public void testFindAll() {
//        List<FlowerInfo> flowerInfoList = flowerInfoMapper.findAll();
//        for (FlowerInfo f : flowerInfoList) {
//            System.out.println(f);
//        }
//    }

//    @Test
//    public void save() {
//        // 模拟新的Flower对象
//        Flower flower = new Flower();
//        flower.setId(0);
//        flower.setFlower_name("紫罗兰");
//        flower.setColor("紫、白、粉、黄等");
//        flower.setBloom_season("冬季至春季");
//        flower.setMeaning("永恒的美、忠诚");
//        flower.setEnvironment("凉爽湿润，半阴至全日照");
//        flower.setMain_use("花坛、花束、香水原料");
//
//        flowerMapper.save(flower);
//    }

//    @Test
//    public void findAll() {
//        List<Flower> flowerList = flowerMapper.findAll();
//        for (Flower f : flowerList) {
//            System.out.println(f);
//        }
//    }
}
