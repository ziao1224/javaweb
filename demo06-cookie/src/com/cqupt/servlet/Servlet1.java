package com.cqupt.servlet;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
@WebServlet("/servlet1")
public class Servlet1 extends HttpServlet {
    @Override
    protected void service(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        //接收请求中username参数
        String username=req.getParameter("username");
        //获得session对象
        HttpSession session=req.getSession();
        //判断请求中有没有一个特殊cookie JSESSIONID 值 *** ***
            //1 如果有
                //根据JSESSIONID找对应session对象
                    //1.1找到了 直接返回
                    //1.2没找到 跳到2 创建之后返回并且向response对象中 存放 一个jessionid的cookie

            //2 如果没有 则创建一个新的session返回，并且向response对象中 存放 一个jessionid的cookie
        System.out.println(session.getId());
        System.out.println(session.isNew());
        //将username存入session
        session.setAttribute("username",username);
        //客户端响应信息
        resp.setContentType("text/html;charset=utf-8");
        resp.getWriter().write("成功");
    }
}
