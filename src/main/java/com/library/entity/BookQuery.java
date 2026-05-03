package com.library.entity;

import com.library.common.PageQuery;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 图书查询参数
 * 继承通用分页参数，再增加图书专用字段
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class BookQuery extends PageQuery {

    /** 分类ID（按分类筛选） */
    private Long categoryId;

    /** 状态（0-下架，1-上架） */
    private Integer status;
}
