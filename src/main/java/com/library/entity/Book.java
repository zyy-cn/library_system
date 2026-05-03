package com.library.entity;

import lombok.Data;
import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * 图书实体类
 * 对应数据库 book 表
 */
@Data
public class Book implements Serializable {
    private static final long serialVersionUID = 1L;

    /** 图书ID */
    private Long id;

    /** ISBN编号 */
    private String isbn;

    /** 书名 */
    private String title;

    /** 作者 */
    private String author;

    /** 出版社 */
    private String publisher;

    /** 出版日期 */
    private LocalDate publishDate;

    /** 分类ID */
    private Long categoryId;

    /** 价格 */
    private BigDecimal price;

    /** 总库存 */
    private Integer totalStock;

    /** 可借数量 */
    private Integer availableStock;

    /** 封面图URL */
    private String coverUrl;

    /** 简介 */
    private String description;

    /** 状态：0-下架，1-上架 */
    private Integer status;

    /** 是否删除：0-否，1-是（软删除） */
    private Integer isDeleted;

    /** 创建时间 */
    private LocalDateTime createTime;

    /** 更新时间 */
    private LocalDateTime updateTime;

    // ============ 关联字段（非数据库字段） ============

    /** 分类名称（联表查询用，不在数据库中） */
    private String categoryName;
}
