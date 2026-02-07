package cn.edu.gdut;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
@MapperScan("cn.edu.gdut.mapper")
public class SsmWebApplication {

    public static void main(String[] args) {
        SpringApplication.run(SsmWebApplication.class, args);
    }

}
