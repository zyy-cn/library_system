package com.library.entity;

import lombok.Data;
import java.io.Serializable;

/**
 * 登录请求参数
 */
@Data
public class LoginRequest implements Serializable {
    private static final long serialVersionUID = 1L;
    /** 登录账号 */
    private String username;
    /** 密码(明文,由后端加密后比对)*/
    private String password;
}