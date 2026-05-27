package com.cqupt.listener;

import jakarta.servlet.annotation.WebListener;
import jakarta.servlet.http.HttpSessionAttributeListener;
import jakarta.servlet.http.HttpSessionBindingEvent;
import jakarta.servlet.http.HttpSessionEvent;
import jakarta.servlet.http.HttpSessionListener;
@WebListener
public class MySessionListener implements HttpSessionListener ,HttpSessionAttributeListener{
    @Override
    public void sessionCreated(HttpSessionEvent se) {
        //任何一个session域对象的创建都会触发该方法的执行
    }

    @Override
    public void sessionDestroyed(HttpSessionEvent se) {
        //任何一个session域对象的销毁都会触发该方法的执行
    }

    @Override
    public void attributeAdded(HttpSessionBindingEvent se) {
        //任何一个session域对象的数据增加都会触发该方法的执行
    }

    @Override
    public void attributeRemoved(HttpSessionBindingEvent se) {
        //任何一个session域对象的数据移除都会触发该方法的执行
    }

    @Override
    public void attributeReplaced(HttpSessionBindingEvent se) {
        //任何一个session域对象的数据修改都会触发该方法的执行
    }
}
