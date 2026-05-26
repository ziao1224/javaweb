package com.cqupt.schdule.service.impl;

import com.cqupt.schdule.dao.SysUserDao;
import com.cqupt.schdule.dao.impl.SysUserDaoImpl;
import com.cqupt.schdule.pojo.SysUser;
import com.cqupt.schdule.service.SysUserService;
import com.cqupt.schdule.util.MD5Util;

public class SysUserServiceImpl implements SysUserService {
    private SysUserDao userDao = new SysUserDaoImpl();
    @Override
    public int regist(SysUser sysUser) {
        sysUser.setUserPwd(MD5Util.encrypt(sysUser.getUserPwd()));

        return userDao.addSysUser(sysUser);
    }

    @Override
    public SysUser findByUsername(String username) {
        return userDao.findByUsername(username);
    }
}
