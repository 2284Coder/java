package com.paper.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.paper.entity.SysRole;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

/**
* @author yangxuejiao
* @description 针对表【sys_role】的数据库操作Mapper
* @createDate 2026-01-29 22:23:51
* @Entity com.paper.entity.SysRole
*/
@Mapper
public interface SysRoleMapper extends BaseMapper<SysRole> {

    int deleteByPrimaryKey(Long id);

    int insert(SysRole record);

    int insertSelective(SysRole record);

    SysRole selectByPrimaryKey(Long id);

    int updateByPrimaryKeySelective(SysRole record);

    int updateByPrimaryKey(SysRole record);

    // 根据userId查询角色code
//    List<String> selectRoleCodeByUserId(Long userId);

}
