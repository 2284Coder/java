package com.paper.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.paper.entity.SysUser;
import org.apache.ibatis.annotations.Mapper;

/**
* @author yangxuejiao
* @description 针对表【sys_user】的数据库操作Mapper
* @createDate 2026-01-29 22:23:51
* @Entity com.paper.entity.SysUser
*/
@Mapper
public interface SysUserMapper extends BaseMapper<SysUser> {

    int deleteByPrimaryKey(Long id);

    int insert(SysUser record);

    int insertSelective(SysUser record);

    SysUser selectByPrimaryKey(Long id);

    int updateByPrimaryKeySelective(SysUser record);

    int updateByPrimaryKey(SysUser record);

}
