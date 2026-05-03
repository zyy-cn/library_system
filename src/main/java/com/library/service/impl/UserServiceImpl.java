package com.library.service.impl;

import com.library.common.BusinessException;
import com.library.common.PageResult;
import com.library.entity.LoginRequest;
import com.library.entity.LoginResponse;
import com.library.entity.User;
import com.library.entity.UserQuery;
import com.library.mapper.UserMapper;
import com.library.service.UserService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * 用户业务实现
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {
    private final UserMapper userMapper;

    @Override
    @Transactional
    public Long register(User user) {
        // 必填校验
        if (user.getUsername() == null || user.getUsername().isBlank()) {
            throw new BusinessException("用户名不能为空");
        }
        if (user.getPassword() == null || user.getPassword().isBlank()) {
            throw new BusinessException("密码不能为空");
        }
        if (user.getUsername().length() < 3 || user.getUsername().length() > 20) {
            throw new BusinessException("用户名长度必须在 3-20 之间");
        }
        if (user.getPassword().length() < 6) {
            throw new BusinessException("密码长度不能少于 6 位");
        }
        // 用户名查重
        User exist = userMapper.selectByUsername(user.getUsername());
        if (exist != null) {
            throw new BusinessException("用户名已存在:" + user.getUsername());
        }
        // 强制:注册的用户默认是读者,状态启用
        user.setRole(1);
        user.setStatus(1);
        // TODO: 后期接入 BCrypt 加密
        userMapper.insert(user);
        log.info("用户注册成功,id={}, username={}", user.getId(), user.getUsername());
        return user.getId();
    }

    @Override
    public LoginResponse login(LoginRequest request) {
        if (request.getUsername() == null || request.getPassword() == null) {
            throw new BusinessException("用户名或密码不能为空");
        }
        User user = userMapper.selectByUsername(request.getUsername());
        if (user == null) {
            throw new BusinessException(401, "用户名或密码错误");
        }
        // TODO: 后期接入 BCrypt 验证
        if (!user.getPassword().equals(request.getPassword())) {
            throw new BusinessException(401, "用户名或密码错误");
        }
        if (user.getStatus() == null || user.getStatus() == 0) {
            throw new BusinessException(403, "账号已被禁用,请联系管理员");
        }
        log.info("用户登录成功,username={}", user.getUsername());
        return new LoginResponse(user);
    }

    @Override
    public User getById(Long id) {
        if (id == null) {
            throw new BusinessException("用户ID不能为空");
        }
        User user = userMapper.selectById(id);
        if (user == null) {
            throw new BusinessException(404, "用户不存在");
        }
        return user;
    }

    @Override
    public PageResult<User> page(UserQuery query) {
        if (query.getPage() == null || query.getPage() < 1) {
            query.setPage(1);
        }
        if (query.getSize() == null || query.getSize() < 1 || query.getSize() > 100) {
            query.setSize(10);
        }
        Long total = userMapper.selectCount(query);
        List<User> records = total > 0 ? userMapper.selectPage(query) : List.of();
        return new PageResult<>(query.getPage(), query.getSize(), total, records);
    }

    @Override
    @Transactional
    public Long create(User user) {
        if (user.getUsername() == null || user.getUsername().isBlank()) {
            throw new BusinessException("用户名不能为空");
        }
        if (user.getPassword() == null || user.getPassword().isBlank()) {
            throw new BusinessException("密码不能为空");
        }
        User exist = userMapper.selectByUsername(user.getUsername());
        if (exist != null) {
            throw new BusinessException("用户名已存在");
        }
        if (user.getRole() == null) {
            user.setRole(1);
        }
        if (user.getStatus() == null) {
            user.setStatus(1);
        }
        userMapper.insert(user);
        log.info("管理员新增用户,id={}, username={}", user.getId(), user.getUsername());
        return user.getId();
    }

    @Override
    @Transactional
    public void update(User user) {
        if (user.getId() == null) {
            throw new BusinessException("用户ID不能为空");
        }
        User exist = userMapper.selectById(user.getId());
        if (exist == null) {
            throw new BusinessException(404, "用户不存在");
        }
        // 不允许通过 update 修改 username
        user.setUsername(null);
        userMapper.updateById(user);
        log.info("更新用户,id={}", user.getId());
    }

    @Override
    @Transactional
    public void delete(Long id) {
        User exist = userMapper.selectById(id);
        if (exist == null) {
            throw new BusinessException(404, "用户不存在");
        }
        // 不允许删除管理员
        if (exist.getRole() != null && exist.getRole() == 0) {
            throw new BusinessException("不允许删除管理员账号");
        }
        // TODO: 等王五的借阅模块完成后,检查未归还借阅记录
        userMapper.deleteById(id);
        log.info("软删除用户,id={}", id);
    }

    @Override
    @Transactional
    public void updateStatus(Long id, Integer status) {
        if (status == null || (status != 0 && status != 1)) {
            throw new BusinessException("状态值非法");
        }
        User exist = userMapper.selectById(id);
        if (exist == null) {
            throw new BusinessException(404, "用户不存在");
        }
        if (exist.getRole() != null && exist.getRole() == 0) {
            throw new BusinessException("不允许禁用管理员账号");
        }
        userMapper.updateStatus(id, status);
        log.info("更新用户状态,id={}, status={}", id, status);
    }
}