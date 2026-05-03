package com.library.service;

import com.library.common.PageResult;
import com.library.entity.Book;
import com.library.entity.BookQuery;

/**
 * 图书业务接口
 */
public interface BookService {

    /** 根据 ID 查询图书 */
    Book getById(Long id);

    /** 分页查询图书 */
    PageResult<Book> page(BookQuery query);

    /** 新增图书 */
    Long create(Book book);

    /** 更新图书 */
    void update(Book book);

    /** 删除图书（逻辑删除） */
    void delete(Long id);

    /** 减少库存（借出时调用） */
    void decreaseStock(Long id);

    /** 增加库存（归还时调用） */
    void increaseStock(Long id);
}
