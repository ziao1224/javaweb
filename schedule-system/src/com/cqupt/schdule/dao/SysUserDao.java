package com.cqupt.schdule.dao;

import com.cqupt.schdule.pojo.SysUser;

public interface SysUserDao {
    int addSysUser(SysUser sysUser);

    SysUser findByUsername(String  username);
}
