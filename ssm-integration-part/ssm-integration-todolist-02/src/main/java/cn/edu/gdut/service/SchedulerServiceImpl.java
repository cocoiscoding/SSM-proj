package cn.edu.gdut.service;

import cn.edu.gdut.entity.Schedule;
import cn.edu.gdut.mapper.SchedulerMapper;
import cn.edu.gdut.utils.PageBean;
import cn.edu.gdut.utils.R;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SchedulerServiceImpl implements SchedulerService {

    @Autowired
    private SchedulerMapper schedulerMapper;

    @Override
    public R page(int pageSize, int currentPage) {
        // 分页
        PageHelper.startPage(currentPage, pageSize);  // 指定分页的配置参数，自动在sql语句后增加limit

        // 查询
        List<Schedule> scheduleList = schedulerMapper.queryList();

        // 分页数据装配
        PageInfo<Schedule>  pageInfo = new PageInfo<>(scheduleList);
        // 1.创建PageBean对象
        PageBean<Schedule> pageBean = new PageBean<>(currentPage, pageSize, pageInfo.getTotal(), pageInfo.getList());
        // 2.PageBean装到R对象中
        R ok = R.ok(pageBean);

        return ok;
    }

    @Override
    public R remove(int id) {
        int rows = schedulerMapper.deleteById(id);
        if (rows > 0) {
            return R.ok(null);
        }

        return R.fail(null);
    }

    @Override
    public R save(Schedule schedule) {
        int rows = schedulerMapper.insert(schedule);
        if (rows > 0) {
            return R.ok(null);
        }

        return R.fail(null);
    }

    @Override
    public R update(Schedule schedule) {
        // 判断id是否为空
        if (schedule.getId() == null) {
            return R.fail("ID为空，无法修改！");
        }

        int rows = schedulerMapper.update(schedule);
        if (rows > 0) {
            return R.ok(null);
        }
        return R.fail(null);
    }
}
