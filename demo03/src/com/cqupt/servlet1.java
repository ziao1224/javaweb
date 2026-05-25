package com.cqupt;

import jakarta.servlet.ServletContext;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
@WebServlet("/servlet1")
public class servlet1 extends HttpServlet {
    @Override
    protected void service(HttpServletRequest req, HttpServletResponse resp)throws SecurityException, IOException{
        System.out.println("servletcontext获取参数");
        ServletContext servletContext = getServletContext();
        ServletContext servletContext1 = req.getServletContext();
        String encoding =servletContext.getInitParameter("encoding");
        System.out.println("encoding:"+encoding);
        String username=servletContext1.getInitParameter("username");
        System.out.println("username:"+username);
    }
}
