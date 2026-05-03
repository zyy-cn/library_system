package com.library.mapper;

import com.library.entity.User;
import com.library.entity.UserQuery;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import java.util.List;

/**
 * 用户数据访问接口
 */
@Mapper
public interface UserMapper {
    /** 按 ID 查询 */
    User selectById(@Param("id") Long id);

    /** 按用户名查询(登录、注册查重用)*/
    User selectByUsername(@Param("username") String username);

    /** 分页查询 */
    List<User> selectPage(UserQuery query);

    /** 统计总数 */
    Long selectCount(UserQuery query);

    /** 新增用户 */
    int insert(User user);

    /** 按 ID 更新 */
    int updateById(User user);

    /** 软删除 */
    int deleteById(@Param("id") Long id);

    /** 修改状态(启用/禁用)*/
    int updateStatus(@Param("id") Long id, @Param("status") Integer status);
}