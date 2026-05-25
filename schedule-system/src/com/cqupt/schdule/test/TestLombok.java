package com.cqupt.schdule.test;

import com.cqupt.schdule.pojo.SysUser;

public class TestLombok {
    public void testAnnotation() {
        SysUser sysUser = new SysUser("1","2",3);
        System.out.println(sysUser.toString());
    }

    public static void main(String[] args) {
        TestLombok testLombok = new TestLombok();
        testLombok.testAnnotation();
    }
}
