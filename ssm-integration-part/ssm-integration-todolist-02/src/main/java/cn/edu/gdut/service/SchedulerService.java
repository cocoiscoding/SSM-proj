package cn.edu.gdut.service;

import cn.edu.gdut.entity.Schedule;
import cn.edu.gdut.utils.R;

public interface SchedulerService {
    R page(int pageSize, int currentPage);

    R remove(int id);

    R save(Schedule schedule);

    R update(Schedule schedule);
}
