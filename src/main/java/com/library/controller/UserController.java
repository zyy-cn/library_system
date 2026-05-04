package com.library.controller;

import com.library.common.PageResult;
import com.library.common.Result;
import com.library.entity.LoginRequest;
import com.library.entity.LoginResponse;
import com.library.entity.User;
import com.library.entity.UserQuery;
import com.library.service.UserService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;

/**
 * 用户管理接口
 */
@Slf4j
@RestController
@RequestMapping("/api/user")
@RequiredArgsConstructor
public class UserController {
    private final UserService userService;

    /** 注册(读者自助) POST /api/user/register */
    @PostMapping("/register")
    public Result<Long> register(@RequestBody User user) {
        Long id = userService.register(user);
        return Result.success("注册成功", id);
    }

    /** 登录 POST /api/user/login */
    @PostMapping("/login")
    public Result<LoginResponse> login(@RequestBody LoginRequest request) {
        LoginResponse response = userService.login(request);
        return Result.success("登录成功", response);
    }

    /** 分页查询读者列表 GET /api/user/list */
    @GetMapping("/list")
    public Result<PageResult<User>> list(UserQuery query) {
        log.info("查询用户列表: {}", query);
        return Result.success(userService.page(query));
    }

    /** 用户详情 GET /api/user/{id} */
    @GetMapping("/{id}")
    public Result<User> detail(@PathVariable Long id) {
        return Result.success(userService.getById(id));
    }

    /** 新增用户(管理员) POST /api/user */
    @PostMapping
    public Result<Long> create(@RequestBody User user) {
        return Result.success("新增成功", userService.create(user));
    }

    /** 修改用户 PUT /api/user/{id} */
    @PutMapping("/{id}")
    public Result<Void> update(@PathVariable Long id, @RequestBody User user) {
        user.setId(id);
        userService.update(user);
        return Result.success("修改成功", null);
    }

    /** 删除用户(软删除) DELETE /api/user/{id} */
    @DeleteMapping("/{id}")
    public Result<Void> delete(@PathVariable Long id) {
        userService.delete(id);
        return Result.success("删除成功", null);
    }

    /** 启用/禁用 PUT /api/user/{id}/status?status=0 */
    @PutMapping("/{id}/status")
    public Result<Void> updateStatus(@PathVariable Long id, @RequestParam Integer status) {
        userService.updateStatus(id, status);
        return Result.success(status == 1 ? "启用成功" : "禁用成功", null);
    }
}