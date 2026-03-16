package com.paper.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.paper.entity.Chapter;
import org.apache.ibatis.annotations.Mapper;

/**
* @author yangxuejiao
* @description 针对表【chapter】的数据库操作Mapper
* @createDate 2026-02-01 16:02:25
* @Entity com.paper.entity.Chapter
*/
@Mapper
public interface ChapterMapper extends BaseMapper<Chapter> {

    int deleteByPrimaryKey(Long id);

    int insert(Chapter record);

    int insertSelective(Chapter record);

    Chapter selectByPrimaryKey(Long id);

    int updateByPrimaryKeySelective(Chapter record);

    int updateByPrimaryKey(Chapter record);

}
