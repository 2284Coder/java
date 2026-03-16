package com.paper.service;

import com.paper.dto.ItemAddDTO;
import com.paper.dto.SelectPaperItemDTO;
import com.paper.dto.SortUpdateDTO;
import com.paper.entity.PaperItem;
import com.baomidou.mybatisplus.extension.service.IService;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
* @author yangxuejiao
* @description 针对表【paper_item(试卷题目关联表，将题库题目挂载到试卷具体大题中)】的数据库操作Service
* @createDate 2026-02-22 19:54:05
*/
public interface PaperItemService extends IService<PaperItem> {

    /**
     * 计算这个section下的最后sort
     */
    Integer selectLastSortBySectionId(ItemAddDTO dto);

    /**
     * 添加题目到试卷大题
     */
    int addPaperItemQuestions(ItemAddDTO dto);

    List<SelectPaperItemDTO> getItems(Long paperId, Long sectionId);

    boolean updateSorts(List<SortUpdateDTO> sorts);
}
