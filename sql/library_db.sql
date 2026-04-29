-- ============================================
-- 图书管理系统 数据库初始化脚本
-- 数据库名：library_db
-- ============================================

-- 1. 创建数据库
DROP DATABASE IF EXISTS library_db;
CREATE DATABASE library_db DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
USE library_db;

-- 2. 用户表
CREATE TABLE `user` (
                        `id` BIGINT PRIMARY KEY AUTO_INCREMENT COMMENT '用户ID',
                        `username` VARCHAR(50) NOT NULL UNIQUE COMMENT '登录账号',
                        `password` VARCHAR(100) NOT NULL COMMENT '密码（建议加密存储）',
                        `real_name` VARCHAR(50) COMMENT '真实姓名',
                        `role` TINYINT NOT NULL DEFAULT 1 COMMENT '角色：0-管理员,1-读者',
                        `phone` VARCHAR(20) COMMENT '手机号',
                        `email` VARCHAR(100) COMMENT '邮箱',
                        `status` TINYINT NOT NULL DEFAULT 1 COMMENT '状态：0-禁用,1-启用',
                        `create_time` DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
                        `update_time` DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间'
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='用户表';

-- 3. 图书分类表
CREATE TABLE `category` (
                            `id` BIGINT PRIMARY KEY AUTO_INCREMENT COMMENT '分类ID',
                            `name` VARCHAR(50) NOT NULL COMMENT '分类名称',
                            `description` VARCHAR(255) COMMENT '分类描述',
                            `create_time` DATETIME DEFAULT CURRENT_TIMESTAMP,
                            `update_time` DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='图书分类表';

-- 4. 图书表
CREATE TABLE `book` (
                        `id` BIGINT PRIMARY KEY AUTO_INCREMENT COMMENT '图书ID',
                        `isbn` VARCHAR(20) NOT NULL UNIQUE COMMENT 'ISBN编号',
                        `title` VARCHAR(200) NOT NULL COMMENT '书名',
                        `author` VARCHAR(100) COMMENT '作者',
                        `publisher` VARCHAR(100) COMMENT '出版社',
                        `publish_date` DATE COMMENT '出版日期',
                        `category_id` BIGINT COMMENT '分类ID',
                        `price` DECIMAL(10,2) COMMENT '价格',
                        `total_stock` INT NOT NULL DEFAULT 0 COMMENT '总库存',
                        `available_stock` INT NOT NULL DEFAULT 0 COMMENT '可借数量',
                        `cover_url` VARCHAR(255) COMMENT '封面图片URL',
                        `description` TEXT COMMENT '简介',
                        `status` TINYINT NOT NULL DEFAULT 1 COMMENT '状态：0-下架,1-上架',
                        `create_time` DATETIME DEFAULT CURRENT_TIMESTAMP,
                        `update_time` DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
                        INDEX `idx_category` (`category_id`),
                        INDEX `idx_title` (`title`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='图书表';

-- 5. 借阅记录表
CREATE TABLE `borrow_record` (
                                 `id` BIGINT PRIMARY KEY AUTO_INCREMENT COMMENT '借阅ID',
                                 `user_id` BIGINT NOT NULL COMMENT '借阅用户ID',
                                 `book_id` BIGINT NOT NULL COMMENT '图书ID',
                                 `borrow_date` DATETIME NOT NULL COMMENT '借阅时间',
                                 `due_date` DATETIME NOT NULL COMMENT '应还时间',
                                 `return_date` DATETIME COMMENT '实际归还时间',
                                 `status` TINYINT NOT NULL DEFAULT 1 COMMENT '状态：1-借阅中,2-已归还,3-已逾期',
                                 `remark` VARCHAR(255) COMMENT '备注',
                                 `create_time` DATETIME DEFAULT CURRENT_TIMESTAMP,
                                 `update_time` DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
                                 INDEX `idx_user` (`user_id`),
                                 INDEX `idx_book` (`book_id`),
                                 INDEX `idx_status` (`status`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='借阅记录表';

-- ============================================
-- 初始化测试数据
-- ============================================

INSERT INTO `user` (`username`, `password`, `real_name`, `role`, `phone`, `email`) VALUES
                                                                                       ('admin', '123456', '系统管理员', 0, '13800000000', 'admin@library.com'),
                                                                                       ('zhangsan', '123456', '张三', 1, '13800000001', 'zhangsan@example.com'),
                                                                                       ('lisi', '123456', '李四', 1, '13800000002', 'lisi@example.com');

INSERT INTO `category` (`name`, `description`) VALUES
                                                   ('计算机', '计算机科学与技术类图书'),
                                                   ('文学', '文学类图书'),
                                                   ('历史', '历史类图书'),
                                                   ('科学', '自然科学类图书');

INSERT INTO `book` (`isbn`, `title`, `author`, `publisher`, `publish_date`, `category_id`, `price`, `total_stock`, `available_stock`, `description`) VALUES
                                                                                                                                                         ('9787111558422', 'Java核心技术 卷I', 'Cay S. Horstmann', '机械工业出版社', '2016-09-01', 1, 119.00, 5, 5, 'Java经典入门书'),
                                                                                                                                                         ('9787121362132', 'Spring实战', 'Craig Walls', '电子工业出版社', '2019-08-01', 1, 99.00, 3, 3, 'Spring Boot 实战指南'),
                                                                                                                                                         ('9787020002207', '红楼梦', '曹雪芹', '人民文学出版社', '1996-12-01', 2, 59.70, 4, 4, '中国古典四大名著之一'),
                                                                                                                                                         ('9787508692067', '人类简史', '尤瓦尔·赫拉利', '中信出版社', '2017-02-01', 3, 68.00, 2, 2, '从动物到上帝');
