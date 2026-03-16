package com.paper.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.paper.dto.ItemAddDTO;
import com.paper.dto.SelectPaperItemDTO;
import com.paper.dto.SortUpdateDTO;
import com.paper.entity.PaperItem;
import com.paper.service.PaperItemService;
import com.paper.mapper.PaperItemMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

/**
* @author yangxuejiao
* @description 针对表【paper_item(试卷题目关联表，将题库题目挂载到试卷具体大题中)】的数据库操作Service实现
* @createDate 2026-02-22 19:54:05
*/
@Service
@RequiredArgsConstructor
public class PaperItemServiceImpl extends ServiceImpl<PaperItemMapper, PaperItem>
    implements PaperItemService{

    private final PaperItemMapper paperItemMapper;
    @Override
    public Integer selectLastSortBySectionId(ItemAddDTO dto) {
        return paperItemMapper.selectLastSortBySectionId(dto.getPaperId(),dto.getSectionId());
    }

    @Override
    public int addPaperItemQuestions(ItemAddDTO dto) {
        PaperItem existing = lambdaQuery()
                .eq(PaperItem::getPaperId, dto.getPaperId())
                .eq(PaperItem::getSectionId, dto.getSectionId())
                .eq(PaperItem::getQuestionId, dto.getQuestionId())
                .one();
        if (existing != null) {
            if (existing.getDeleted() != null && existing.getDeleted() == 1) {
                this.removeById(existing.getId());
            } else {
                return -1;
            }
        }
        Integer lastSort = selectLastSortBySectionId(dto);
        PaperItem paperItem = PaperItem.builder()
                .paperId(dto.getPaperId())
                .sectionId(dto.getSectionId())
                .questionId(dto.getQuestionId())
                .score(dto.getScore() == null ? 0 : dto.getScore())
                .sort(lastSort == null ? 1 : lastSort + 1)
                .createdAt(LocalDateTime.now())
                .updatedAt(LocalDateTime.now())
                .build();
        return paperItemMapper.insertSelective(paperItem);

    }

    @Override
    public List<SelectPaperItemDTO> getItems(Long paperId, Long sectionId) {
        return paperItemMapper.selectByPaperAndSection(paperId, sectionId);
    }

    @Override
    public boolean updateSorts(List<SortUpdateDTO> sorts) {
        if (sorts == null || sorts.isEmpty()) {
            return true;
        }
        List<PaperItem> list = new ArrayList<>(sorts.size());
        for (SortUpdateDTO s : sorts) {
            PaperItem pi = PaperItem.builder()
                    .id(s.getId())
                    .sort(s.getSort())
                    .updatedAt(LocalDateTime.now())
                    .build();
            list.add(pi);
        }
        return this.updateBatchById(list);
    }
}




