package com.cqupt.schdule.pojo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Objects;
@AllArgsConstructor
@NoArgsConstructor
@Data
public class SysUser {
    private String userPwd;
    private String username;
    private Integer uid;
}
