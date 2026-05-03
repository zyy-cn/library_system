package com.library.service.impl;

import com.library.common.BusinessException;
import com.library.common.PageResult;
import com.library.entity.Book;
import com.library.entity.BookQuery;
import com.library.mapper.BookMapper;
import com.library.service.BookService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.StringUtils;

import java.time.LocalDateTime;
import java.util.List;

/**
 * 图书业务实现类
 */
@Service
public class BookServiceImpl implements BookService {

    @Autowired
    private BookMapper bookMapper;

    @Override
    public Book getById(Long id) {
        if (id == null || id <= 0) {
            throw new BusinessException("图书 ID 不能为空");
        }
        Book book = bookMapper.selectById(id);
        if (book == null) {
            throw new BusinessException("图书不存在");
        }
        return book;
    }

    @Override
    public PageResult<Book> page(BookQuery query) {
        if (query == null) {
            query = new BookQuery();
        }
        Long total = bookMapper.selectCount(query);
        List<Book> records = bookMapper.selectPage(query);
        return new PageResult<>(query.getPage(), query.getSize(), total, records);
    }

    @Override
    @Transactional
    public Long create(Book book) {
        // 参数校验
        if (book == null) {
            throw new BusinessException("图书信息不能为空");
        }
        if (!StringUtils.hasText(book.getIsbn())) {
            throw new BusinessException("ISBN 不能为空");
        }
        if (!StringUtils.hasText(book.getTitle())) {
            throw new BusinessException("书名不能为空");
        }
        // ISBN 唯一性校验
        Book exists = bookMapper.selectByIsbn(book.getIsbn());
        if (exists != null) {
            throw new BusinessException("ISBN 已存在：" + book.getIsbn());
        }
        // 默认值
        if (book.getTotalStock() == null || book.getTotalStock() < 0) {
            book.setTotalStock(0);
        }
        if (book.getAvailableStock() == null) {
            book.setAvailableStock(book.getTotalStock());
        }
        if (book.getStatus() == null) {
            book.setStatus(1); // 1-上架
        }
        book.setIsDeleted(0);
        LocalDateTime now = LocalDateTime.now();
        book.setCreateTime(now);
        book.setUpdateTime(now);
        bookMapper.insert(book);
        return book.getId();
    }

    @Override
    @Transactional
    public void update(Book book) {
        if (book == null || book.getId() == null) {
            throw new BusinessException("图书 ID 不能为空");
        }
        Book exists = bookMapper.selectById(book.getId());
        if (exists == null) {
            throw new BusinessException("图书不存在");
        }
        book.setUpdateTime(LocalDateTime.now());
        bookMapper.updateById(book);
    }

    @Override
    @Transactional
    public void delete(Long id) {
        if (id == null || id <= 0) {
            throw new BusinessException("图书 ID 不能为空");
        }
        Book exists = bookMapper.selectById(id);
        if (exists == null) {
            throw new BusinessException("图书不存在");
        }
        bookMapper.deleteById(id);
    }

    @Override
    @Transactional
    public void decreaseStock(Long id) {
        Book book = getById(id);
        if (book.getAvailableStock() == null || book.getAvailableStock() <= 0) {
            throw new BusinessException("库存不足，无法借出");
        }
        int rows = bookMapper.updateStock(id, -1);
        if (rows == 0) {
            throw new BusinessException("库存更新失败，请重试");
        }
    }

    @Override
    @Transactional
    public void increaseStock(Long id) {
        Book book = getById(id);
        if (book.getAvailableStock() != null
                && book.getTotalStock() != null
                && book.getAvailableStock() >= book.getTotalStock()) {
            throw new BusinessException("可用库存已达总库存上限");
        }
        int rows = bookMapper.updateStock(id, 1);
        if (rows == 0) {
            throw new BusinessException("库存更新失败，请重试");
        }
    }
}
