package com.library.common;

import lombok.Data;

import java.io.Serializable;

/**
 * 统一响应封装类
 * 所有 Controller 接口返回该类型，保证前后端数据格式一致
 *
 * @param <T> 返回数据的类型
 */
@Data
public class Result<T> implements Serializable {

    private static final long serialVersionUID = 1L;

    /** 状态码：200-成功，其他-失败 */
    private Integer code;

    /** 提示信息 */
    private String message;

    /** 返回的数据 */
    private T data;

    // ==================== 私有构造方法 ====================
    private Result() {}

    private Result(Integer code, String message, T data) {
        this.code = code;
        this.message = message;
        this.data = data;
    }

    // ==================== 成功响应 ====================

    /** 成功，无数据 */
    public static <T> Result<T> success() {
        return new Result<>(200, "成功", null);
    }

    /** 成功，带数据 */
    public static <T> Result<T> success(T data) {
        return new Result<>(200, "成功", data);
    }

    /** 成功，自定义消息和数据 */
    public static <T> Result<T> success(String message, T data) {
        return new Result<>(200, message, data);
    }

    // ==================== 失败响应 ====================

    /** 失败，默认 500 错误 */
    public static <T> Result<T> error(String message) {
        return new Result<>(500, message, null);
    }

    /** 失败，自定义状态码和消息 */
    public static <T> Result<T> error(Integer code, String message) {
        return new Result<>(code, message, null);
    }

    // ==================== 常用状态码常量 ====================

    /** 参数错误 400 */
    public static <T> Result<T> badRequest(String message) {
        return new Result<>(400, message, null);
    }

    /** 未登录 401 */
    public static <T> Result<T> unauthorized(String message) {
        return new Result<>(401, message, null);
    }

    /** 无权限 403 */
    public static <T> Result<T> forbidden(String message) {
        return new Result<>(403, message, null);
    }

    /** 资源不存在 404 */
    public static <T> Result<T> notFound(String message) {
        return new Result<>(404, message, null);
    }
}
