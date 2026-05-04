package com.library.controller;

import com.library.common.PageResult;
import com.library.common.Result;
import com.library.dto.BorrowQuery;
import com.library.dto.BorrowRequest;
import com.library.entity.BorrowRecord;
import com.library.service.BorrowService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Slf4j
@RestController
@RequestMapping("/api/borrow")
@RequiredArgsConstructor
public class BorrowController {

    private final BorrowService borrowService;

    @PostMapping
    public Result<BorrowRecord> borrow(@RequestBody BorrowRequest request) {
        log.info("借书请求: {}", request);
        return Result.success("借书成功", borrowService.borrowBook(request));
    }

    @PutMapping("/{id}/return")
    public Result<BorrowRecord> returnBook(@PathVariable Long id) {
        log.info("还书请求: borrowId={}", id);
        return Result.success("还书成功", borrowService.returnBook(id));
    }

    @PutMapping("/{id}/renew")
    public Result<BorrowRecord> renew(@PathVariable Long id,
                                      @RequestParam(required = false) Integer days) {
        log.info("续借请求: borrowId={}, days={}", id, days);
        return Result.success("续借成功", borrowService.renewBook(id, days));
    }

    @GetMapping("/{id}")
    public Result<BorrowRecord> detail(@PathVariable Long id) {
        return Result.success(borrowService.getById(id));
    }

    @GetMapping("/list")
    public Result<PageResult<BorrowRecord>> list(BorrowQuery query) {
        return Result.success(borrowService.page(query));
    }

    @GetMapping("/overdue")
    public Result<List<BorrowRecord>> overdue() {
        return Result.success(borrowService.getOverdueList());
    }

    @PostMapping("/check-overdue")
    public Result<Integer> checkOverdue() {
        return Result.success("检测完成", borrowService.checkAndMarkOverdue());
    }
}