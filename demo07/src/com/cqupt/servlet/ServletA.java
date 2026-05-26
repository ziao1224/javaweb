package com.cqupt.servlet;

import jakarta.servlet.ServletContext;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
@WebServlet("/servletA")
public class ServletA extends HttpServlet {
    @Override
    protected void service(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        req.setAttribute("request","requestmessage");
        HttpSession session=req.getSession();
        session.setAttribute("session","sessionmessage");
        ServletContext application =getServletContext();
        application.setAttribute("application","applicationmessage");

        //获取请求域数据
        String reqMessage = (String) req.getAttribute("request");
        System.out.println("请求域："+reqMessage);
//        //请求转发到servletB（为了使请求域可以传递到servletB）
//        req.getRequestDispatcher("servletB").forward(req,resp);
    }
}
