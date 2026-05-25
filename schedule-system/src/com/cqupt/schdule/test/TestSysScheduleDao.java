package com.cqupt.schdule.test;

import com.cqupt.schdule.dao.SysScheduleDao;
import com.cqupt.schdule.dao.impl.SysScheduleDaoImpl;
import com.cqupt.schdule.pojo.SysSchedule;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import java.util.List;

public class TestSysScheduleDao {
    private  static  SysScheduleDao sysScheduleDao;
    @BeforeClass
    public  static void initSysScheduleDao(){
        sysScheduleDao=new SysScheduleDaoImpl();
    }
    @Test
    public void testAdd(){
        SysSchedule sysSchedule=new SysSchedule(null,2,"学习数据库",1);
        int rows=sysScheduleDao.addSchedule(sysSchedule);
        System.out.println(rows);
    }
    @Test
    public void testfindAll(){
        List<SysSchedule> sysScheduleList= sysScheduleDao.findALL();
        sysScheduleList.forEach(System.out::println);
    }
}
