package com.cqupt.schdule.dao.impl;

import com.cqupt.schdule.dao.BaseDao;
import com.cqupt.schdule.dao.SysUserDao;
import com.cqupt.schdule.pojo.SysUser;

import java.util.List;

public class SysUserDaoImpl extends BaseDao implements SysUserDao {
    @Override
    public int addSysUser(SysUser sysUser) {
        String sql="insert into sys_user values(null,?,?)";
        return baseUpdate(sql,sysUser.getUsername(),sysUser.getUserPwd());
    }

    @Override
    public SysUser findByUsername(String username) {
        String sql="select uid,username,user_pwd userPwd from sys_user where username=?";
        List<SysUser> sysUserList=baseQuery(SysUser.class,sql,username);
        return sysUserList!=null&&sysUserList.size()>0?sysUserList.get(0):null;
    }
}
