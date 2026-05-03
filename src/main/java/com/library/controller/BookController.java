package com.library.controller;

import com.library.common.PageResult;
import com.library.common.Result;
import com.library.entity.Book;
import com.library.entity.BookQuery;
import com.library.service.BookService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

/**
 * 图书管理 Controller
 */
@RestController
@RequestMapping("/api/book")
public class BookController {

    @Autowired
    private BookService bookService;

    /** 根据 ID 查询图书详情 */
    @GetMapping("/{id}")
    public Result<Book> getById(@PathVariable Long id) {
        return Result.success(bookService.getById(id));
    }

    /** 分页查询图书列表 */
    @GetMapping("/list")
    public Result<PageResult<Book>> list(BookQuery query) {
        return Result.success(bookService.page(query));
    }

    /** 新增图书 */
    @PostMapping
    public Result<Long> create(@RequestBody Book book) {
        return Result.success(bookService.create(book));
    }

    /** 更新图书 */
    @PutMapping("/{id}")
    public Result<Void> update(@PathVariable Long id, @RequestBody Book book) {
        book.setId(id);
        bookService.update(book);
        return Result.success();
    }

    /** 删除图书 */
    @DeleteMapping("/{id}")
    public Result<Void> delete(@PathVariable Long id) {
        bookService.delete(id);
        return Result.success();
    }

    /** 减少库存（借出） */
    @PostMapping("/{id}/decrease-stock")
    public Result<Void> decreaseStock(@PathVariable Long id) {
        bookService.decreaseStock(id);
        return Result.success();
    }

    /** 增加库存（归还） */
    @PostMapping("/{id}/increase-stock")
    public Result<Void> increaseStock(@PathVariable Long id) {
        bookService.increaseStock(id);
        return Result.success();
    }
}
