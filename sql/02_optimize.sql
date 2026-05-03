-- ============================================
-- 数据库结构优化脚本
-- 编写人：袁哥
-- 日期：2026-04-29
-- 说明：在 library_db.sql 基础上做的优化与扩展
-- ============================================
USE library_db;

-- 1. 扩展密码字段长度（为 BCrypt 加密预留）
ALTER TABLE `user`
    MODIFY COLUMN `password` VARCHAR(255) NOT NULL COMMENT '密码（BCrypt加密存储）';

-- 2. 添加软删除字段
ALTER TABLE `book`
    ADD COLUMN `is_deleted` TINYINT NOT NULL DEFAULT 0
    COMMENT '是否删除：0-否,1-是' AFTER `status`;

ALTER TABLE `user`
    ADD COLUMN `is_deleted` TINYINT NOT NULL DEFAULT 0
    COMMENT '是否删除：0-否,1-是' AFTER `status`;

-- 3. 添加外键约束（保证数据一致性）
ALTER TABLE `book`
    ADD CONSTRAINT `fk_book_category`
        FOREIGN KEY (`category_id`) REFERENCES `category`(`id`)
            ON DELETE SET NULL ON UPDATE CASCADE;

ALTER TABLE `borrow_record`
    ADD CONSTRAINT `fk_borrow_user`
        FOREIGN KEY (`user_id`) REFERENCES `user`(`id`)
            ON DELETE RESTRICT ON UPDATE CASCADE;

ALTER TABLE `borrow_record`
    ADD CONSTRAINT `fk_borrow_book`
        FOREIGN KEY (`book_id`) REFERENCES `book`(`id`)
            ON DELETE RESTRICT ON UPDATE CASCADE;

-- 4. 添加联合索引（提升查询性能）
CREATE INDEX `idx_borrow_user_status` ON `borrow_record`(`user_id`, `status`);
CREATE INDEX `idx_book_status_deleted` ON `book`(`status`, `is_deleted`);
CREATE INDEX `idx_user_role_deleted` ON `user`(`role`, `is_deleted`);

-- 5. 补充测试数据
INSERT INTO `user` (`username`, `password`, `real_name`, `role`, `phone`, `email`) VALUES
                                                                                       ('wangwu', '123456', '王五', 1, '13800000003', 'wangwu@example.com'),
                                                                                       ('zhaoliu', '123456', '赵六', 1, '13800000004', 'zhaoliu@example.com');

INSERT INTO `book` (`isbn`, `title`, `author`, `publisher`, `publish_date`, `category_id`, `price`, `total_stock`, `available_stock`, `description`) VALUES
                                                                                                                                                         ('9787115547989', 'Python编程从入门到实践', 'Eric Matthes', '人民邮电出版社', '2020-10-01', 1, 89.00, 6, 6, 'Python经典入门教材'),
                                                                                                                                                         ('9787508671000', '活着', '余华', '作家出版社', '2012-08-01', 2, 28.00, 5, 5, '现代文学经典作品'),
                                                                                                                                                         ('9787508658186', '万历十五年', '黄仁宇', '中华书局', '2014-08-01', 3, 36.00, 3, 3, '历史学名著');

INSERT INTO `borrow_record` (`user_id`, `book_id`, `borrow_date`, `due_date`, `status`) VALUES
                                                                                            (2, 1, '2026-04-20 10:00:00', '2026-05-20 10:00:00', 1),
                                                                                            (3, 3, '2026-04-15 14:30:00', '2026-05-15 14:30:00', 1);
