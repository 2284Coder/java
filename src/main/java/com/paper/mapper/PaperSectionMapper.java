package com.paper.mapper;

import com.baomidou.mybatisplus.core.conditions.Wrapper;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.paper.entity.PaperSection;
import org.apache.ibatis.annotations.Mapper;
import com.paper.entity.PaperSection;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.session.ResultHandler;

import java.io.Serializable;
import java.util.Collection;
import java.util.List;
import java.util.Map;

/**
* @author yangxuejiao
* @description 针对表【paper_section(试卷大题表，存储试卷的大题结构)】的数据库操作Mapper
* @createDate 2026-02-22 20:12:13
* @Entity paper.domain.PaperSection
*/
@Mapper
public interface PaperSectionMapper extends BaseMapper<PaperSection> {

    int deleteByPrimaryKey(Long id);

    int insert(PaperSection record);

    int insertSelective(PaperSection record);

    PaperSection selectByPrimaryKey(Long id);

    int updateByPrimaryKeySelective(PaperSection record);

    int updateByPrimaryKey(PaperSection record);

    /**
     * 查询指定试卷下未删除的最大sort值
     */
    Integer selectMaxSortByPaperId(@Param("paperId") Long paperId);

    /**
     * 插入新的试卷大题列表
     */
    Long insertPaperSection(@Param("paperSection") PaperSection paperSection);

    List<PaperSection> listByPaperId(@Param("paperId") Long paperId);
}
