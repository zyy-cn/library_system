package com.library.common;

import lombok.Getter;

/**
 * 自定义业务异常
 * 用于业务逻辑中主动抛出的可预期错误
 * 例如：用户名已存在、图书库存不足、订单状态不正确等
 */
@Getter
public class BusinessException extends RuntimeException {

    /** 错误状态码，默认 500 */
    private final Integer code;

    public BusinessException(String message) {
        super(message);
        this.code = 500;
    }

    public BusinessException(Integer code, String message) {
        super(message);
        this.code = code;
    }
}
