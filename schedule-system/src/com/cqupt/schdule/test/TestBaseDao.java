package com.cqupt.schdule.test;

import com.cqupt.schdule.dao.BaseDao;
import com.cqupt.schdule.pojo.SysSchedule;
import com.cqupt.schdule.pojo.SysUser;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import java.util.List;

public class TestBaseDao {
    private static  BaseDao baseDao;
    @BeforeClass
    public  static  void initBaseDao(){
        baseDao = new BaseDao();
    }
    @Test
    public void testBaseQueryObject(){
        String sql="select count(1) from sys_user";
        Long count = baseDao.baseQueryObject(Long.class,sql);
        System.out.println(count);
    }
    @Test
    public void testBaseQuery(){
        String sql= "select uid,username,user_pwd userPwd from sys_user";
        List<SysUser> sysUserList= baseDao.baseQuery(SysUser.class,sql);
        sysUserList.forEach(System.out::println);
    }
    @Test
    public void testBaseUpdate(){
        String sql="insert into sys_schedule values(null,?,?,?)";
        int rows=baseDao.baseUpdate(sql,1,"吃饭",0);
        System.out.println(rows);
    }
}
