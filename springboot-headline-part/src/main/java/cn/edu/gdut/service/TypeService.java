package cn.edu.gdut.service;

import cn.edu.gdut.entity.Type;
import cn.edu.gdut.utils.Result;
import com.baomidou.mybatisplus.extension.service.IService;

/**
* @author coocg
* @description 针对表【news_type】的数据库操作Service
* @createDate 2026-01-14 14:34:26
*/
public interface TypeService extends IService<Type> {

    /**
     * 返回所有类别数据
     * @return
     */
    Result findAllTypes();
}
