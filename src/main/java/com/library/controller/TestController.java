package com.library.controller;

import com.library.common.BusinessException;
import com.library.common.Result;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;

/**
 * 测试接口 Controller
 * 用于验证 Spring Boot 框架是否正常工作
 */
@Slf4j
@RestController
@RequestMapping("/api/test")
public class TestController {

    /**
     * 测试接口 1：最简单的 hello
     * 访问：http://localhost:8080/api/test/hello
     */
    @GetMapping("/hello")
    public Result<String> hello() {
        log.info("收到 /api/test/hello 请求");
        return Result.success("Hello, Library Management System!");
    }

    /**
     * 测试接口 2：带参数的接口
     * 访问：http://localhost:8080/api/test/greet?name=张三
     */
    @GetMapping("/greet")
    public Result<String> greet(@RequestParam(defaultValue = "朋友") String name) {
        log.info("收到 /api/test/greet 请求，name={}", name);
        return Result.success("你好，" + name + "！欢迎使用图书管理系统");
    }

    /**
     * 测试接口 3：返回对象数据
     * 访问：http://localhost:8080/api/test/info
     */
    @GetMapping("/info")
    public Result<Map<String, Object>> info() {
        Map<String, Object> data = new HashMap<>();
        data.put("projectName", "图书管理系统");
        data.put("version", "1.0.0");
        data.put("author", "团队开发");
        data.put("framework", "Spring Boot 3.5.14");
        data.put("jdk", "17");
        return Result.success(data);
    }

    /**
     * 测试接口 4：测试业务异常处理
     * 访问：http://localhost:8080/api/test/error
     * 应该返回 {"code":500,"message":"这是一个测试业务异常","data":null}
     */
    @GetMapping("/error")
    public Result<Void> testError() {
        throw new BusinessException("这是一个测试业务异常");
    }

    /**
     * 测试接口 5：测试系统异常（除零）
     * 访问：http://localhost:8080/api/test/exception
     * 应该被全局异常处理器捕获，返回 500 错误
     */
    @GetMapping("/exception")
    public Result<Integer> testException() {
        int result = 10 / 0;  // 故意制造异常
        return Result.success(result);
    }
}
