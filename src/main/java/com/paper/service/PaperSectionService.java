package com.paper.service;

import com.paper.dto.SectionAddDTO;
import com.paper.dto.SortUpdateDTO;
import com.paper.entity.PaperSection;
import com.baomidou.mybatisplus.extension.service.IService;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
* @author yangxuejiao
* @description 针对表【paper_section(试卷大题表，存储试卷的大题结构)】的数据库操作Service
* @createDate 2026-02-22 19:54:05
*/
public interface PaperSectionService extends IService<PaperSection> {

    /**
     * 查询指定试卷下未删除的最大sort值
     */
    Integer selectMaxSortByPaperId(Long paperId);

    /**
     * 插入新的试卷大题列表
     */
    Long insertPaperSection(SectionAddDTO sectionAddDTO);

    List<PaperSection> listByPaperId(Long paperId);

    boolean updateSorts(List<SortUpdateDTO> sorts);
}
