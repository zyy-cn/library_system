package com.library.dto;

import lombok.Data;

import java.io.Serializable;

@Data
public class BorrowRequest implements Serializable {
    private static final long serialVersionUID = 1L;

    private Long userId;
    private Long bookId;
    private Integer borrowDays = 30;
    private String remark;
}