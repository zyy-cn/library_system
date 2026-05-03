package com.library.common;

import lombok.Data;
import java.io.Serializable;
import java.util.List;

/**
 * 通用分页结果
 *
 * @param <T> 数据类型
 */
@Data
public class PageResult<T> implements Serializable {
    private static final long serialVersionUID = 1L;

    /** 当前页 */
    private Integer page;

    /** 每页数量 */
    private Integer size;

    /** 总记录数 */
    private Long total;

    /** 总页数 */
    private Integer totalPages;

    /** 数据列表 */
    private List<T> records;

    public PageResult(Integer page, Integer size, Long total, List<T> records) {
        this.page = page;
        this.size = size;
        this.total = total;
        this.records = records;
        this.totalPages = (int) Math.ceil((double) total / size);
    }
}
