package com.library.dto;

import lombok.Data;

import java.io.Serializable;

@Data
public class BorrowQuery implements Serializable {
    private static final long serialVersionUID = 1L;

    private Integer pageNum = 1;
    private Integer pageSize = 10;
    private Long userId;
    private Long bookId;
    private Integer status;
    private String keyword;

    public Integer getOffset() {
        int p = pageNum == null || pageNum < 1 ? 1 : pageNum;
        int s = pageSize == null || pageSize < 1 ? 10 : pageSize;
        return (p - 1) * s;
    }
}