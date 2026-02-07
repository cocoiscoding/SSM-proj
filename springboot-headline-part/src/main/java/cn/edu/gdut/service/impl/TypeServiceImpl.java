package cn.edu.gdut.service.impl;

import cn.edu.gdut.utils.Result;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import cn.edu.gdut.entity.Type;
import cn.edu.gdut.service.TypeService;
import cn.edu.gdut.mapper.TypeMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
* @author coocg
* @description 针对表【news_type】的数据库操作Service实现
* @createDate 2026-01-14 14:34:26
*/
@Service
public class TypeServiceImpl extends ServiceImpl<TypeMapper, Type>
    implements TypeService{

    @Autowired
    private TypeMapper typeMapper;

    /**
     * 查询所有类别数据
     * @return
     */
    @Override
    public Result findAllTypes() {
        List<Type> typeList = typeMapper.selectList(null);
        return Result.ok(typeList);
    }
}




