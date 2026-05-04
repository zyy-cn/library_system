package com.library.service;

import com.library.common.PageResult;
import com.library.dto.BorrowQuery;
import com.library.dto.BorrowRequest;
import com.library.entity.BorrowRecord;

import java.util.List;

/**
 * 借阅业务接口
 */
public interface BorrowService {

    /** 借书 */
    BorrowRecord borrowBook(BorrowRequest request);

    /** 还书 */
    BorrowRecord returnBook(Long borrowId);

    /** 续借（默认延长15天） */
    BorrowRecord renewBook(Long borrowId, Integer extraDays);

    /** 按ID查询借阅详情 */
    BorrowRecord getById(Long id);

    /** 分页查询 */
    PageResult<BorrowRecord> page(BorrowQuery query);

    /** 查询所有逾期记录 */
    List<BorrowRecord> getOverdueList();

    /** 检测并标记逾期记录（返回标记的条数） */
    int checkAndMarkOverdue();
}