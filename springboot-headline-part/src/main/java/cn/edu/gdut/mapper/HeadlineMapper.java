package cn.edu.gdut.mapper;

import cn.edu.gdut.entity.Headline;
import cn.edu.gdut.entity.vo.PortalVo;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import org.apache.ibatis.annotations.Param;

import java.util.Map;

/**
* @author coocg
* @description 针对表【news_headline】的数据库操作Mapper
* @createDate 2026-01-14 14:34:26
* @Entity cn.edu.gdut.entity.Headline
*/
public interface HeadlineMapper extends BaseMapper<Headline> {
    IPage<Map> selectMyPage(IPage iPage, @Param("portalVo") PortalVo portalVo);

    Map queryDetailMap(Integer hid);
}




