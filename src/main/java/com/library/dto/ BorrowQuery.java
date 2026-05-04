package com.library.dto;

import lombok.Data;

import java.io.Serializable;

/**
 * 借阅记录查询参数
 */
@Data
public class BorrowQuery implements Serializable {
    private static final long serialVersionUID = 1L;

    /** 当前页（默认1） */
    private Integer pageNum = 1;

    /** 每页大小（默认10） */
    private Integer pageSize = 10;

    /** 用户ID筛选 */
    private Long userId;

    /** 图书ID筛选 */
    private Long bookId;

    /** 状态：1-借阅中，2-已归还，3-已逾期 */
    private Integer status;

    /** 关键词（搜索书名、用户名） */
    private String keyword;

    /**
     * 计算分页偏移量（offset = (pageNum - 1) * pageSize）
     * MyBatis 的 LIMIT #{pageSize} OFFSET #{offset} 中用到
     */
    public Integer getOffset() {
        int p = pageNum == null || pageNum < 1 ? 1 : pageNum;
        int s = pageSize == null || pageSize < 1 ? 10 : pageSize;
        return (p - 1) * s;
    }
}