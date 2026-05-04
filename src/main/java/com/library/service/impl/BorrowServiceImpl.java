package com.library.service.impl;

import com.library.common.BusinessException;
import com.library.common.PageResult;
import com.library.dto.BorrowQuery;
import com.library.dto.BorrowRequest;
import com.library.entity.Book;
import com.library.entity.BorrowRecord;
import com.library.entity.User;
import com.library.mapper.BorrowRecordMapper;
import com.library.service.BookService;
import com.library.service.BorrowService;
import com.library.service.UserService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

/**
 * 借阅业务实现
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class BorrowServiceImpl implements BorrowService {

    private final BorrowRecordMapper borrowMapper;
    private final BookService bookService;
    private final UserService userService;

    /** 默认借阅30天 */
    private static final int DEFAULT_BORROW_DAYS = 30;

    /** 默认续借15天 */
    private static final int DEFAULT_RENEW_DAYS = 15;

    /** 单人最多同时借阅本数 */
    private static final int MAX_BORROW_LIMIT = 5;

    // ========================= 借书 =========================
    @Override
    @Transactional(rollbackFor = Exception.class)
    public BorrowRecord borrowBook(BorrowRequest request) {
        // 1. 参数校验
        if (request == null || request.getUserId() == null || request.getBookId() == null) {
            throw new BusinessException("用户ID和图书ID不能为空");
        }

        // 2. 校验读者（getById内部不存在会自动抛异常）
        User user = userService.getById(request.getUserId());
        if (user.getStatus() != null && user.getStatus() == 0) {
            throw new BusinessException("读者账户已被禁用，无法借阅");
        }

        // 3. 校验图书及库存（getById内部不存在会自动抛异常）
        Book book = bookService.getById(request.getBookId());
        if (book.getAvailableStock() == null || book.getAvailableStock() <= 0) {
            throw new BusinessException("图书库存不足，无法借阅");
        }

        // 4. 检查重复借阅（同一用户、同一本书、未归还）
        BorrowRecord activeBorrow = borrowMapper.selectActiveBorrow(
                request.getUserId(), request.getBookId());
        if (activeBorrow != null) {
            throw new BusinessException("您已借阅此书且尚未归还，请勿重复借阅");
        }

        // 5. 检查借阅上限
        BorrowQuery query = new BorrowQuery();
        query.setUserId(request.getUserId());
        query.setStatus(1);
        long activeCount = borrowMapper.selectCount(query);
        if (activeCount >= MAX_BORROW_LIMIT) {
            throw new BusinessException("单人最多同时借阅" + MAX_BORROW_LIMIT + "本，请先归还后再借");
        }

        // 6. 确定借阅天数
        int borrowDays = request.getBorrowDays() != null ? request.getBorrowDays() : DEFAULT_BORROW_DAYS;

        // 7. 减库存（调用张三的接口）
        bookService.decreaseStock(request.getBookId());

        // 8. 写入借阅记录
        BorrowRecord record = new BorrowRecord();
        record.setUserId(request.getUserId());
        record.setBookId(request.getBookId());
        record.setBorrowDate(LocalDateTime.now());
        record.setDueDate(LocalDateTime.now().plusDays(borrowDays));
        record.setStatus(1);
        record.setRemark(request.getRemark());

        borrowMapper.insert(record);

        log.info("借书成功 userId={}, bookId={}, borrowId={}, dueDate={}",
                request.getUserId(), request.getBookId(), record.getId(), record.getDueDate());

        // 9. 返回完整记录（联表）
        return borrowMapper.selectById(record.getId());
    }

    // ========================= 还书 =========================
    @Override
    @Transactional(rollbackFor = Exception.class)
    public BorrowRecord returnBook(Long borrowId) {
        if (borrowId == null) {
            throw new BusinessException("借阅记录ID不能为空");
        }

        BorrowRecord record = borrowMapper.selectById(borrowId);
        if (record == null) {
            throw new BusinessException("借阅记录不存在");
        }
        if (record.getStatus() != null && record.getStatus() == 2) {
            throw new BusinessException("该书已归还，请勿重复操作");
        }

        // 增加库存（调用张三的接口）
        bookService.increaseStock(record.getBookId());

        // 更新借阅记录
        BorrowRecord update = new BorrowRecord();
        update.setId(borrowId);
        update.setReturnDate(LocalDateTime.now());
        update.setStatus(2);
        borrowMapper.updateById(update);

        log.info("还书成功 borrowId={}", borrowId);
        return borrowMapper.selectById(borrowId);
    }

    // ========================= 续借 =========================
    @Override
    @Transactional(rollbackFor = Exception.class)
    public BorrowRecord renewBook(Long borrowId, Integer extraDays) {
        if (borrowId == null) {
            throw new BusinessException("借阅记录ID不能为空");
        }

        BorrowRecord record = borrowMapper.selectById(borrowId);
        if (record == null) {
            throw new BusinessException("借阅记录不存在");
        }
        if (record.getStatus() != null && record.getStatus() != 1) {
            throw new BusinessException("仅借阅中的记录可续借");
        }

        // 检查是否已逾期
        if (record.getDueDate() != null && record.getDueDate().isBefore(LocalDateTime.now())) {
            throw new BusinessException("已逾期，请先归还后再借");
        }

        // 确定延长天数
        int days = extraDays != null ? extraDays : DEFAULT_RENEW_DAYS;

        // 更新应还日期
        BorrowRecord update = new BorrowRecord();
        update.setId(borrowId);
        update.setDueDate(record.getDueDate().plusDays(days));
        borrowMapper.updateById(update);

        log.info("续借成功 borrowId={}, 延长{}天", borrowId, days);
        return borrowMapper.selectById(borrowId);
    }

    // ========================= 查询详情 =========================
    @Override
    public BorrowRecord getById(Long id) {
        BorrowRecord record = borrowMapper.selectById(id);
        if (record == null) {
            throw new BusinessException("借阅记录不存在");
        }
        return record;
    }

    // ========================= 分页查询 =========================
    @Override
    public PageResult<BorrowRecord> page(BorrowQuery query) {
        if (query == null) {
            query = new BorrowQuery();
        }
        if (query.getPageNum() == null || query.getPageNum() < 1) {
            query.setPageNum(1);
        }
        if (query.getPageSize() == null || query.getPageSize() < 1) {
            query.setPageSize(10);
        }

        long total = borrowMapper.selectCount(query);
        List<BorrowRecord> records = total > 0 ? borrowMapper.selectPage(query) : List.of();
        return new PageResult<>(query.getPageNum(), query.getPageSize(), total, records);
    }

    // ========================= 逾期列表 =========================
    @Override
    public List<BorrowRecord> getOverdueList() {
        return borrowMapper.selectOverdueRecords(LocalDateTime.now());
    }

    // ========================= 逾期检测 =========================
    @Override
    @Transactional(rollbackFor = Exception.class)
    public int checkAndMarkOverdue() {
        int count = borrowMapper.batchUpdateOverdue(LocalDateTime.now());
        if (count > 0) {
            log.info("自动检测逾期：标记{}条记录", count);
        }
        return count;
    }
}