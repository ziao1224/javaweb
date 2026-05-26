package com.cqupt.schdule.controller;

import com.cqupt.schdule.pojo.SysUser;
import com.cqupt.schdule.service.SysUserService;
import com.cqupt.schdule.service.impl.SysUserServiceImpl;
import com.cqupt.schdule.util.MD5Util;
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

    /**
     * 接受用户登录请求，完成登录业务接口。
     * @param req
     * @param resp
     * @throws ServletException
     * @throws IOException
     */
    protected void login(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
    //接受用户名和密码
        String username=req.getParameter("username");
        String userPwd=req.getParameter("userPwd");
    //调用服务层方法，根据用户名查询用户信息
    SysUser loginUser = userService.findByUsername(username);
    if(loginUser==null){
        resp.sendRedirect("/loginUsernameError.html");
    } else if (! MD5Util.encrypt(userPwd).equals(loginUser.getUserPwd())) {
        resp.sendRedirect("/loginUserPwdError.html");
    }else {
        resp.sendRedirect("/showSchedule.html");
    }
        //判断密码是否匹配
    //跳转到首页
    }
}
