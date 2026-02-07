package cn.edu.gdut.service.impl;

import cn.edu.gdut.entity.vo.PortalVo;
import cn.edu.gdut.utils.JwtHelper;
import cn.edu.gdut.utils.Result;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import cn.edu.gdut.entity.Headline;
import cn.edu.gdut.service.HeadlineService;
import cn.edu.gdut.mapper.HeadlineMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.baomidou.mybatisplus.core.metadata.IPage;

import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
* @author coocg
* @description 针对表【news_headline】的数据库操作Service实现
* @createDate 2026-01-14 14:34:26
*/
@Service
public class HeadlineServiceImpl extends ServiceImpl<HeadlineMapper, Headline>
    implements HeadlineService{

    @Autowired
    private HeadlineMapper headlineMapper;

    @Autowired
    private JwtHelper jwtHelper;

    /**
     * 首页数据查询
     * 1. 分页查询
     * 2. 拼接到result中
     * 注意：
     * 1）查询需要自己写sql，因为要分页
     * 2）返回的结果应该是List<Map>
     * @param portalVo
     * @return
     */
    @Override
    public Result findNewsPage(PortalVo portalVo) {
        // 这里有个问题：分页查询永远都是第一页
        // IPage应该传两个参数：当前页数、每页条数。如果不传，那么默认第一页、每页10
        IPage<Map> page = new Page<>(portalVo.getPageNum(), portalVo.getPageSize());
        headlineMapper.selectMyPage(page, portalVo);  // 要自己写sql语句

        List<Map> records = page.getRecords();  // 数据集合

        // 好的现在来构造要返回的数据
        Map data = new HashMap();
        data.put("pageData", records);
        data.put("pageNum", page.getCurrent());
        data.put("pageSize", page.getSize());
        data.put("totalPage", page.getPages());
        data.put("totalSize",  page.getTotal());

        Map pageInfo = new HashMap();
        pageInfo.put("pageInfo", data);

        return Result.ok(pageInfo);
    }

    /**
     * 根据id查询详情
     * 1. 阅读量+1
     * 2. 查询db（多表查询）
     * @param hid
     * @return
     */
    @Override
    public Result showHeadlineDetail(Integer hid) {
        // 先查询，再改阅读量（涉及乐观锁）
        Map data = headlineMapper.queryDetailMap(hid);

        // 数据装进result
        Map headLineMap = new HashMap();
        headLineMap.put("headline", data);

        // 修改阅读量
        Headline hl = new Headline();
        hl.setHid((Integer) data.get("hid"));
        hl.setVersion((Integer) data.get("version"));
        // 阅读量+1
        hl.setPageViews((Integer) data.get("pageViews") + 1);
        headlineMapper.updateById(hl);

        return Result.ok(headLineMap);
    }

    /**
     * 发布帖子
     * 注意：这里先要考虑用户的登陆状态（拦截器）
     * 1. 补全headline对象，前端只传来title、article和type，其他属性都要补上
     * 2. 要补publisher属性，要从token里拿uid
     * @param headline
     * @return
     */
    @Override
    public Result publish(Headline headline, String token) {

        // 1. 从token里拿到uid
        int userId = jwtHelper.getUserId(token).intValue();

        // 2. 补全headline对象
        headline.setPublisher(userId);
        headline.setPageViews(0);  // 阅读量
        headline.setCreateTime(new Date());  // 创建时间
        headline.setUpdateTime(new Date());  // 更新时间

        // 3. 插入db
        headlineMapper.insert(headline);

        return Result.ok(null);
    }

    /**
     * 修改帖子
     * 1. 根据hid查询最近version
     * 2. 要改updateTime
     * @param headline
     * @return
     */
    @Override
    public Result updateHeadline(Headline headline) {
        int version = headlineMapper.selectById(headline.getHid()).getVersion();  // 拿到version
        headline.setVersion(version);
        headline.setUpdateTime(new Date());
        headlineMapper.updateById(headline);
        return Result.ok(null);
    }

    /**
     * 删除帖子
     * 由于设置了deleted列，所以这里直接删就好了
     * @param hid
     * @return
     */
    @Override
    public Result removeByHid(Integer hid) {
        headlineMapper.deleteById(hid);
        return Result.ok(null);
    }
}




