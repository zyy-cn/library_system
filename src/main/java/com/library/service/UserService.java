package com.library.service;

import com.library.common.PageResult;
import com.library.entity.LoginRequest;
import com.library.entity.LoginResponse;
import com.library.entity.User;
import com.library.entity.UserQuery;

/**
 * 用户业务接口
 */
public interface UserService {
    /** 注册(读者自助)*/
    Long register(User user);

    /** 登录 */
    LoginResponse login(LoginRequest request);

    /** 按 ID 查询 */
    User getById(Long id);

    /** 分页查询 */
    PageResult<User> page(UserQuery query);

    /** 新增用户(管理员操作)*/
    Long create(User user);

    /** 更新用户信息 */
    void update(User user);

    /** 软删除 */
    void delete(Long id);

    /** 启用/禁用 */
    void updateStatus(Long id, Integer status);
}