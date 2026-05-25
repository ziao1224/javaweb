package com.cqupt.schdule.controller;

import com.cqupt.schdule.pojo.SysUser;
import com.cqupt.schdule.service.SysUserService;
import com.cqupt.schdule.service.impl.SysUserServiceImpl;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

@WebServlet("/user/*")
public class SysUserController extends BaseController {
    private SysUserService userService = new SysUserServiceImpl();

    protected void regist(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String username=req.getParameter("username");
        String userPwd=req.getParameter("userPwd");
        SysUser sysUser=new SysUser(username,userPwd,null);
        int rows=userService.regist(sysUser);
        System.out.println(rows);
        if(rows>0){
            resp.sendRedirect("/registSuccess.html");
        }else {
            resp.sendRedirect("/registFail.html");
        }

    }
}
