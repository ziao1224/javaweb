package com.cqupt.schdule.dao.impl;

import com.cqupt.schdule.dao.BaseDao;
import com.cqupt.schdule.dao.SysScheduleDao;
import com.cqupt.schdule.pojo.SysSchedule;

import java.util.List;

public class SysScheduleDaoImpl extends BaseDao implements SysScheduleDao {
    /**
     *
     * @param sysSchedule
     * @return
     */
    @Override
    public int addSchedule(SysSchedule sysSchedule) {
        String sql="insert into sys_schedule values(DEFAULT,?,?,?)";
        int rows=baseUpdate(sql,sysSchedule.getUid(),sysSchedule.getTitle(),sysSchedule.getCompleted());
        return rows;
    }

    @Override
    public List<SysSchedule> findALL() {
        String sql="select * from sys_schedule";
        List<SysSchedule> sysScheduleList=baseQuery(SysSchedule.class,sql);
        return sysScheduleList;
    }
}
