package com.paper.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.paper.entity.SysUserRole;
import org.apache.ibatis.annotations.Mapper;

/**
* @author yangxuejiao
* @description 针对表【sys_user_role】的数据库操作Mapper
* @createDate 2026-01-29 22:23:51
* @Entity com.paper.entity.SysUserRole
*/
@Mapper
public interface SysUserRoleMapper extends BaseMapper<SysUserRole> {

    int deleteByPrimaryKey(Long id);

    int insert(SysUserRole record);

    int insertSelective(SysUserRole record);

    SysUserRole selectByPrimaryKey(Long id);

    int updateByPrimaryKeySelective(SysUserRole record);

    int updateByPrimaryKey(SysUserRole record);

}
