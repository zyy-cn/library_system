package com.library.mapper;

import com.library.entity.Book;
import com.library.entity.BookQuery;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import java.util.List;

/**
 * 图书数据访问接口
 */
@Mapper
public interface BookMapper {

    /** 按 ID 查询图书（含分类名） */
    Book selectById(@Param("id") Long id);

    /** 按 ISBN 查询（用于查重） */
    Book selectByIsbn(@Param("isbn") String isbn);

    /** 分页查询图书列表 */
    List<Book> selectPage(BookQuery query);

    /** 查询符合条件的图书总数 */
    Long selectCount(BookQuery query);

    /** 新增图书 */
    int insert(Book book);

    /** 按 ID 更新图书 */
    int updateById(Book book);

    /** 软删除图书（标记 is_deleted=1） */
    int deleteById(@Param("id") Long id);

    /**
     * 修改图书库存（借书减库存、还书加库存）
     * @param id 图书ID
     * @param delta 变化量（-1 借出，+1 归还）
     */
    int updateStock(@Param("id") Long id, @Param("delta") Integer delta);
}
