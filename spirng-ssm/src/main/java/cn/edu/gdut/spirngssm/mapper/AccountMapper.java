package cn.edu.gdut.spirngssm.mapper;

import cn.edu.gdut.spirngssm.entity.Account;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface AccountMapper {
    // 保存账户数据
    void save(Account account);
    // 查询账户数据
    List<Account> findAll();
}
