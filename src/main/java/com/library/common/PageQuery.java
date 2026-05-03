package com.library.common;

import lombok.Data;
import java.io.Serializable;

/**
 * 通用分页查询参数
 */
@Data
public class PageQuery implements Serializable {
    private static final long serialVersionUID = 1L;

    /** 页码，从 1 开始 */
    private Integer page = 1;

    /** 每页数量 */
    private Integer size = 10;

    /** 搜索关键词（可选） */
    private String keyword;

    /**
     * 计算 SQL 的 OFFSET 值
     */
    public Integer getOffset() {
        return (page - 1) * size;
    }
}
