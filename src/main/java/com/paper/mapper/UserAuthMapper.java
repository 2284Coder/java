package com.paper.mapper;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

import java.util.List;

/**
 * @author yangxuejiao
 * @description
 * @createDate 2026/2/1 12:21
 */
@Mapper
public interface UserAuthMapper {

    @Select("""
        SELECT r.code
        FROM sys_role r 
        JOIN sys_user_role ur ON ur.role_id = r.id
        WHERE ur.user_id = #{userId}
    """)
    List<String> selectRoleCodeByUserId(Long userId);

}
