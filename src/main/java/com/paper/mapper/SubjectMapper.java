package com.paper.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.fasterxml.jackson.databind.ser.Serializers;
import com.paper.entity.Subject;
import org.apache.ibatis.annotations.Mapper;

/**
* @author yangxuejiao
* @description 针对表【subject】的数据库操作Mapper
* @createDate 2026-02-01 16:02:25
* @Entity com.paper.entity.Subject
*/
@Mapper
public interface SubjectMapper extends BaseMapper<Subject> {

    int deleteByPrimaryKey(Long id);

    int insert(Subject record);

    int insertSelective(Subject record);

    Subject selectByPrimaryKey(Long id);

    int updateByPrimaryKeySelective(Subject record);

    int updateByPrimaryKey(Subject record);

}
