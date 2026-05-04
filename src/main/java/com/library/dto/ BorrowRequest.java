package com.library.dto;

import lombok.Data;

import java.io.Serializable;

/**
 * 借书请求参数
 */
@Data
public class BorrowRequest implements Serializable {
    private static final long serialVersionUID = 1L;

    /** 用户ID（必填） */
    private Long userId;

    /** 图书ID（必填） */
    private Long bookId;

    /** 借阅天数，默认30天 */
    private Integer borrowDays = 30;

    /** 备注 */
    private String remark;
}