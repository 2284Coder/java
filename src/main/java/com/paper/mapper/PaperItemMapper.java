package com.paper.mapper;

import com.baomidou.mybatisplus.core.conditions.Wrapper;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.paper.dto.ItemAddDTO;
import com.paper.dto.SelectPaperItemDTO;
import com.paper.entity.PaperItem;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.session.ResultHandler;

import java.io.Serializable;
import java.util.Collection;
import java.util.List;
import java.util.Map;

/**
* @author yangxuejiao
* @description 针对表【paper_item(试卷题目关联表，将题库题目挂载到试卷具体大题中)】的数据库操作Mapper
* @createDate 2026-02-22 20:12:13
* @Entity paper.domain.PaperItem
*/
@Mapper
public interface PaperItemMapper extends BaseMapper<PaperItem> {

    int deleteByPrimaryKey(Long id);

    int insert(PaperItem record);

    int insertSelective(PaperItem record);

    PaperItem selectByPrimaryKey(Long id);

    int updateByPrimaryKeySelective(PaperItem record);

    int updateByPrimaryKey(PaperItem record);

    // 计算这个 section 下的最后 sort
    Integer selectLastSortBySectionId(@Param("paperId") Long paperId,
                                      @Param("sectionId") Long sectionId);

    List<SelectPaperItemDTO> selectByPaperAndSection(@Param("paperId") Long paperId, @Param("sectionId") Long sectionId);
}
