package com.library.entity;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;

import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * 借阅记录实体类，对应数据库 borrow_record 表
 */
@Data
public class BorrowRecord implements Serializable {
    private static final long serialVersionUID = 1L;

    private Long id;
    private Long userId;
    private Long bookId;

    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime borrowDate;

    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime dueDate;

    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime returnDate;

    /** 状态：1-借阅中，2-已归还，3-已逾期 */
    private Integer status;

    private String remark;

    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime createTime;

    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime updateTime;

    // ===== 联表查询扩展字段（不映射到数据库表） =====
    /** 借阅人账号 */
    private String username;
    /** 借阅人真实姓名 */
    private String realName;
    /** 书名 */
    private String bookTitle;
    /** 书作者 */
    private String bookAuthor;
    /** 书ISBN */
    private String bookIsbn;
}