package cn.edu.gdut.mapper;

import cn.edu.gdut.entity.Schedule;

import java.util.List;

public interface SchedulerMapper {
    List<Schedule> queryList();

    int deleteById(int id);

    int insert(Schedule schedule);

    int update(Schedule schedule);
}
