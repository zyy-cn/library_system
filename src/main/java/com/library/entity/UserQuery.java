package com.library.entity;

import com.library.common.PageQuery;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 用户查询参数
 * 继承通用分页参数 PageQuery,再增加用户专用字段
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class UserQuery extends PageQuery {
    /** 角色筛选:0-管理员,1-读者 */
    private Integer role;
    /** 状态筛选:0-禁用,1-启用 */
    private Integer status;
}