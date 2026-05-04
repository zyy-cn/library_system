package com.library.mapper;

import com.library.dto.BorrowQuery;
import com.library.entity.BorrowRecord;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.time.LocalDateTime;
import java.util.List;

@Mapper
public interface BorrowRecordMapper {

    int insert(BorrowRecord record);

    int updateById(BorrowRecord record);

    BorrowRecord selectById(@Param("id") Long id);

    List<BorrowRecord> selectPage(BorrowQuery query);

    long selectCount(BorrowQuery query);

    BorrowRecord selectActiveBorrow(@Param("userId") Long userId, @Param("bookId") Long bookId);

    List<BorrowRecord> selectOverdueRecords(@Param("now") LocalDateTime now);

    int batchUpdateOverdue(@Param("now") LocalDateTime now);
}