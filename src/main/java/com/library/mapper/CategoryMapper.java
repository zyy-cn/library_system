package com.library.mapper;

import com.library.entity.Category;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import java.util.List;

/**
 * 图书分类数据访问接口
 */
@Mapper
public interface CategoryMapper {

    /** 查询所有分类 */
    List<Category> selectAll();

    /** 按 ID 查询 */
    Category selectById(@Param("id") Long id);

    /** 新增分类 */
    int insert(Category category);

    /** 更新分类 */
    int updateById(Category category);

    /** 删除分类 */
    int deleteById(@Param("id") Long id);
}
