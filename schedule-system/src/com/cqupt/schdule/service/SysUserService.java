package com.cqupt.schdule.service;

import com.cqupt.schdule.pojo.SysUser;

public interface SysUserService {
    int regist(SysUser sysUser);

    SysUser findByUsername(String username);
}
