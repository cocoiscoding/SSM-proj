package cn.edu.gdut.mybatisquick;

import cn.edu.gdut.mybatisquick.entity.Flower;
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
    public void testSelect() throws IOException {
        // 读取配置文件
        InputStream inputStream = Resources.getResourceAsStream("sqlMapConfig.xml");
        // 拿到sql session工厂对象
        SqlSessionFactory sqlSessionFactory = new SqlSessionFactoryBuilder().build(inputStream);
        // 拿到sql session对象
        SqlSession sqlSession = sqlSessionFactory.openSession();
        // 执行sql，参数是mapper映射文件中的 namespace+id
        List<Flower> flowerList = sqlSession.selectList("flowerMapper.findAll");

        for (Flower f : flowerList) {
            System.out.println(f);
        }

        // 释放资源
        sqlSession.close();
        inputStream.close();
    }

    @Test
    public void testInsert() throws IOException {
        // 读取配置文件
        InputStream inputStream = Resources.getResourceAsStream("sqlMapConfig.xml");
        // 拿到sql session工厂对象
        SqlSessionFactory sqlSessionFactory = new SqlSessionFactoryBuilder().build(inputStream);
        // 拿到sql session对象
        SqlSession sqlSession = sqlSessionFactory.openSession();
        
        // 需要加入的信息（封装成一个entity）
        Flower flower = new Flower(0, "铃兰", "白色", "春季",
                "幸福归来、纯洁", "阴凉湿润，排水良好的腐殖土", "观赏、花束、香精提取");
        
        // 执行sql
        int res = sqlSession.insert("flowerMapper.save", flower);

        // 注意，mybatis默认不提交事务，所以操作是无效的（主要是更新操作，查询没事^^）
        // 所以要通过sqlsession提交事务！
        sqlSession.commit();

        System.out.println(res);

        // 释放资源
        sqlSession.close();
        inputStream.close();
    }

    @Test
    public void testUpdate() throws IOException {
        // 读取配置文件
        InputStream inputStream = Resources.getResourceAsStream("sqlMapConfig.xml");
        // 拿到sql session工厂对象
        SqlSessionFactory sqlSessionFactory = new SqlSessionFactoryBuilder().build(inputStream);
        // 拿到sql session对象
        SqlSession sqlSession = sqlSessionFactory.openSession();

        // 需要加入的信息（封装成一个entity）
        Flower flower = new Flower(0, "风信子", "蓝、紫、白、粉等", "春季",
                "喜悦、生命", "凉爽湿润，阳光充足", "观赏、切花、盆栽");

        int res = sqlSession.update("flowerMapper.update", flower);

        // 要通过sqlsession提交事务！
        sqlSession.commit();

        System.out.println(res);

        sqlSession.close();
        inputStream.close();
    }

    @Test
    public void testDelete() throws IOException {
        // 读取配置文件
        InputStream inputStream = Resources.getResourceAsStream("sqlMapConfig.xml");
        // 拿到sql session工厂对象
        SqlSessionFactory sqlSessionFactory = new SqlSessionFactoryBuilder().build(inputStream);
        // 拿到sql session对象
        SqlSession sqlSession = sqlSessionFactory.openSession();

        int res = sqlSession.delete("flowerMapper.delete", "勿忘我");

        // 要通过sqlsession提交事务！
        sqlSession.commit();

        System.out.println(res);

        sqlSession.close();
        inputStream.close();
    }
}
