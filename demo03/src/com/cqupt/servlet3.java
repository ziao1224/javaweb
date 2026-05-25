package com.cqupt;

import jakarta.servlet.ServletContext;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.FileOutputStream;
import java.io.IOException;

@WebServlet("/servlet3")
public class servlet3 extends HttpServlet {
    @Override
    protected void service(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        //向upload上传文件
//        String path ="D:\\weball\\out\\artifacts\\demo03_war_exploded\\upload";
        ServletContext servletContext=getServletContext();
        String path = servletContext.getRealPath("upload");
        System.out.println("path:"+path);
        FileOutputStream fos= new FileOutputStream(path+"/a.txt");


    }
}
