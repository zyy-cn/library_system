package com.library.entity;

import lombok.Data;
import java.io.Serializable;

/**
 * 登录响应
 */
@Data
public class LoginResponse implements Serializable {
    private static final long serialVersionUID = 1L;
    /** 用户信息(不含密码,因 User 上有 @JsonIgnore) */
    private User userInfo;
    /** 登录令牌(暂时用 userId 占位,后续接入 JWT 再扩展)*/
    private String token;

    public LoginResponse(User user) {
        this.userInfo = user;
        this.token = "user-" + user.getId(); // 临时 token
    }
}