package com.cqupt.schdule.dao.impl;

import com.cqupt.schdule.dao.BaseDao;
import com.cqupt.schdule.dao.SysUserDao;
import com.cqupt.schdule.pojo.SysUser;

public class SysUserDaoImpl extends BaseDao implements SysUserDao {
    @Override
    public int addSysUser(SysUser sysUser) {
        String sql="insert into sys_user values(null,?,?)";
        return baseUpdate(sql,sysUser.getUsername(),sysUser.getUserPwd());
    }
}
