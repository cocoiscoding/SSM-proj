package cn.edu.gdut.mapper;

import cn.edu.gdut.entity.Account;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

import java.util.List;

@Mapper
public interface AccountMapper {
    @Select("select * from account")
    List<Account> queryAll();

    @Insert("insert into account values ((select max(id)+1 from account a), #{name}, #{money})")
    int insert(Account account);
}
