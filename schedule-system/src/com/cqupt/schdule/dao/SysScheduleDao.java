package com.cqupt.schdule.dao;

import com.cqupt.schdule.pojo.SysSchedule;

import java.util.List;

public interface SysScheduleDao {
    int addSchedule(SysSchedule sysSchedule);
    List<SysSchedule> findALL();
}
