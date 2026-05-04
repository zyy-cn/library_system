package com.library.mapper;

import com.library.dto.BorrowQuery;
import com.library.entity.BorrowRecord;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.time.LocalDateTime;
import java.util.List;

/**
 * 借阅记录数据访问接口
 */
@Mapper
public interface BorrowRecordMapper {

    /** 新增借阅记录 */
    int insert(BorrowRecord record);

    /** 按ID更新（部分字段） */
    int updateById(BorrowRecord record);

    /** 按ID查询（联表查询，返回用户名、书名） */
    BorrowRecord selectById(@Param("id") Long id);

    /** 分页查询 */
    List<BorrowRecord> selectPage(BorrowQuery query);

    /** 统计总数 */
    long selectCount(BorrowQuery query);

    /** 检查用户是否已借同一本书且未归还，用于借书时的重复借阅校验 */
    BorrowRecord selectActiveBorrow(@Param("userId") Long userId, @Param("bookId") Long bookId);

    /** 查询所有逾期未归还的记录 */
    List<BorrowRecord> selectOverdueRecords(@Param("now") LocalDateTime now);

    /** 批量更新为逾期状态 */
    int batchUpdateOverdue(@Param("now") LocalDateTime now);
}