package cn.edu.gdut.springjdbc;

import cn.edu.gdut.springjdbc.domain.Flower;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.test.context.ContextConfiguration;
import org.springframework.test.context.junit4.SpringJUnit4ClassRunner;

import java.util.List;

@RunWith(SpringJUnit4ClassRunner.class)
@ContextConfiguration("classpath:applicationContext.xml")
public class JdbcTemplateCRUDTest {

    @Autowired
    private JdbcTemplate jdbcTemplate;

    @Test
    public void testUpdate() {
        int res = jdbcTemplate.update(
                "update db4j.flowers set color=?, bloom_season=?, meaning=?, environment=?, main_use=? where flower_name=?",
                "红、粉、白、紫等", "春末至夏初", "富贵、繁荣", "阳光充足，凉爽干燥", "观赏、药用、庭院种植", "牡丹"
        );
        System.out.println(res);
    }

    @Test
    public void testQueryAll() {
        List<Flower> flowerList = jdbcTemplate.query("select * from db4j.flowers", new BeanPropertyRowMapper<>(Flower.class));
        for (Flower flower : flowerList) {
            System.out.println(flower);
        }
    }

    @Test
    public void testQueryById() {
        Flower f = jdbcTemplate.queryForObject("select * from db4j.flowers where id=?", new BeanPropertyRowMapper<>(Flower.class), 2);
        System.out.println(f);
    }

    @Test
    public void testDelete() {
        int res = jdbcTemplate.update(
                "delete from db4j.flowers where flower_name=?",
                "梅花"
        );
        System.out.println(res);
    }

    @Test
    public void testQueryCount() {
        int count = jdbcTemplate.queryForObject("select count(*) from db4j.flowers", Integer.class);
        System.out.println(count);
    }
}
