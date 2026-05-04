package com.library.task;

import com.library.service.BorrowService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

/**
 * 借阅相关定时任务
 */
@Slf4j
@Component
@RequiredArgsConstructor
public class BorrowScheduledTask {

    private final BorrowService borrowService;

    /**
     * 每天凌晨1点检测逾期记录
     * cron表达式: 秒 分 时 日 月 周
     */
    @Scheduled(cron = "0 0 1 * * ?")
    public void checkOverdueDaily() {
        log.info("==== 开始执行每日逾期检测 ====");
        try {
            int count = borrowService.checkAndMarkOverdue();
            log.info("==== 逾期检测完成, 共标记 {} 条记录 ====", count);
        } catch (Exception e) {
            log.error("逾期检测失败", e);
        }
    }
}