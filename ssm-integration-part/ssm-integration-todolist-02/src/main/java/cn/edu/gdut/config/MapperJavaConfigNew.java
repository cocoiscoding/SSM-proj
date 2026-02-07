package cn.edu.gdut.config;

import com.github.pagehelper.PageInterceptor;
import org.apache.ibatis.logging.slf4j.Slf4jImpl;
import org.apache.ibatis.session.AutoMappingBehavior;
import org.mybatis.spring.SqlSessionFactoryBean;
import org.mybatis.spring.mapper.MapperScannerConfigurer;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.io.support.PathMatchingResourcePatternResolver;

import javax.sql.DataSource;
import java.util.Properties;

/**
 * Dao层配置类：连接池、sqlSessionFactory、mapper代理对象
 *
 * 这里是配置方式2：去掉MyBatis外部配置文件，所有MB的属性都在这里设置！
 */

@Configuration  // 这是配置类
public class MapperJavaConfigNew {

    // 把sqlSessionFactory放到容器
    // MyBatis会提供一个 sqlSessionFactoryBean -> getObject() -> sqlSessionFactory实例化
    // 是的就是浪费你一个下午时间的那个
    // 注意：还需要外部指定MyBatis的配置xml
    @Bean
    public SqlSessionFactoryBean sqlSessionFactory(DataSource dataSource) throws Exception {
        SqlSessionFactoryBean sqlSessionFactory = new SqlSessionFactoryBean();  // 创建sqlSessionFactoryBean对象

        // 1. 指定连接池
        sqlSessionFactory.setDataSource(dataSource);
        // 2. 指定MB的配置文件的功能（去掉外部xml，所以全写在这里了）

        // 对应<setting>标签
        /**
         * <settings>
         *         <!-- 开启驼峰式映射-->
         *         <setting name="mapUnderscoreToCamelCase" value="true"/>
         *         <!-- 开启logback日志输出-->
         *         <setting name="logImpl" value="SLF4J"/>
         *         <!--开启resultMap自动映射 -->
         *         <setting name="autoMappingBehavior" value="FULL"/>
         *     </settings>
         */
        org.apache.ibatis.session.Configuration configuration = new org.apache.ibatis.session.Configuration();
        configuration.setMapUnderscoreToCamelCase(true);  // 开启驼峰模式
        configuration.setLogImpl(Slf4jImpl.class);  // 开启logback日志输出
        configuration.setAutoMappingBehavior(AutoMappingBehavior.FULL);  // 开启ResultMap自动映射
        // 存储setting
        sqlSessionFactory.setConfiguration(configuration);

        // 别名，对应<typeAliases>
        /**
         * <typeAliases>
         *         <!-- 给实体类起别名 -->
         *         <package name="com.atguigu.pojo"/>
         *     </typeAliases>
         */
        sqlSessionFactory.setTypeAliasesPackage("cn.edu.gdut.entity");

        // 分页插件 <plugins>
        /**
         * <plugins>
         *         <plugin interceptor="com.github.pagehelper.PageInterceptor">
         *             <!--
         *                 helperDialect：分页插件会自动检测当前的数据库链接，自动选择合适的分页方式。
         *                 你可以配置helperDialect属性来指定分页插件使用哪种方言。配置时，可以使用下面的缩写值：
         *                 oracle,mysql,mariadb,sqlite,hsqldb,postgresql,db2,sqlserver,informix,h2,sqlserver2012,derby
         *             -->
         *             <property name="helperDialect" value="mysql"/>
         *         </plugin>
         *     </plugins>
         */
        PageInterceptor pageInterceptor = new PageInterceptor();
        Properties properties = new Properties();
        properties.setProperty("helperDialect", "mysql");
        sqlSessionFactory.setPlugins(pageInterceptor);

        sqlSessionFactory.setMapperLocations(
                new PathMatchingResourcePatternResolver().getResources("classpath:cn/edu/gdut/mapper/*.xml"));

        return sqlSessionFactory;
    }

    /**
     * 把mapper代理对象放到容器，相当于扫包
     * <mappers>
     *     <package name="cn.edu.gdut.mybatisanno.mapper"/>
     * </mappers>
     * @return
     */
    @Bean
    public MapperScannerConfigurer mapperScannerConfigurer() {
        MapperScannerConfigurer mapperScannerConfigurer = new MapperScannerConfigurer();
        mapperScannerConfigurer.setBasePackage("cn.edu.gdut.mapper");  // mapper层和mapper.xml所在的共同包，所以这两个路径要一致

        return mapperScannerConfigurer;
    }

}
