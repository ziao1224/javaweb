package com.cqupt.schdule.pojo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Objects;
@AllArgsConstructor
@NoArgsConstructor
@Data
public class SysUser {

    private String username;
    private String userPwd;
    private Integer uid;


}
