package com.cqupt.filters;

import jakarta.servlet.*;
import jakarta.servlet.annotation.WebFilter;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;

/**
 * 日志过滤器 记录请求的历史，将日志打印到控制台
 *
 * 1实现filter接口
 * 2重写过滤方法
 * 3配置过滤器
 */
@WebFilter("/*")
public class LoggingFilter implements Filter {
    private SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
    /**
     * 过滤请求和响应的方法
     * @param servletRequest
     * @param servletResponse
     * @param filterChain
     * @throws IOException
     * @throws ServletException
     */
    @Override
    public void doFilter(ServletRequest servletRequest, ServletResponse servletResponse, FilterChain filterChain) throws IOException, ServletException {
        /**
         * 1.请求到达目标之前的功能代码
         * 2.放行代码
         * 3.响应之前 HttpServletResponse转换为响应报文之前的功能代码
         */

        //参数父转子
        HttpServletRequest request = (HttpServletRequest) servletRequest;
        HttpServletResponse response = (HttpServletResponse) servletResponse;

        //请求到达目标资源之前打印日志 yyyy-MM-dd HH:mm:ss ***被访问了
        String requestURI =request.getRequestURI();
        String datetime = dateFormat.format(new Date());
        String beforeLogging =requestURI+"在"+datetime+"被访问了";
        System.out.println(beforeLogging);
        long t1 = System.currentTimeMillis();

        filterChain.doFilter(servletRequest, servletResponse);
        long t2 = System.currentTimeMillis();
        //响应之前的功能代码
        String afterLogging =requestURI+"资源在"+datetime+"的请求耗时"+(t2-t1)+"毫秒";
        System.out.println(afterLogging);


    }
}
