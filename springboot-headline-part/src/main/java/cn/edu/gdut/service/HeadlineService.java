package cn.edu.gdut.service;

import cn.edu.gdut.entity.Headline;
import cn.edu.gdut.entity.vo.PortalVo;
import cn.edu.gdut.utils.Result;
import com.baomidou.mybatisplus.extension.service.IService;

/**
* @author coocg
* @description 针对表【news_headline】的数据库操作Service
* @createDate 2026-01-14 14:34:26
*/
public interface HeadlineService extends IService<Headline> {

    /**
     * 首页数据查询
     * @param portalVo
     * @return
     */
    Result findNewsPage(PortalVo portalVo);

    /**
     * 根据id查询详情
     * @param hid
     * @return
     */
    Result showHeadlineDetail(Integer hid);

    /**
     * 发布帖子
     * @param headline
     * @return
     */
    Result publish(Headline headline, String token);


    /**
     * 修改帖子
     * @param headline
     * @return
     */
    Result updateHeadline(Headline headline);

    /**
     * 删除帖子
     * @param hid
     * @return
     */
    Result removeByHid(Integer hid);
}
