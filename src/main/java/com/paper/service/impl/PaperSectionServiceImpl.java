package com.paper.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.paper.dto.SectionAddDTO;
import com.paper.dto.SortUpdateDTO;
import com.paper.entity.PaperSection;
import com.paper.service.PaperSectionService;
import com.paper.mapper.PaperSectionMapper;
import lombok.Builder;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

/**
* @author yangxuejiao
* @description 针对表【paper_section(试卷大题表，存储试卷的大题结构)】的数据库操作Service实现
* @createDate 2026-02-22 19:54:05
*/
@Service
@RequiredArgsConstructor
@Builder
public class PaperSectionServiceImpl extends ServiceImpl<PaperSectionMapper, PaperSection>
    implements PaperSectionService{

    private final PaperSectionMapper paperSectionMapper;


    @Override
    public Integer selectMaxSortByPaperId(Long paperId) {
        return paperSectionMapper.selectMaxSortByPaperId(paperId);
    }

    @Override
    public Long insertPaperSection(SectionAddDTO sectionAddDTO) {
        Integer sort = selectMaxSortByPaperId(sectionAddDTO.getPaperId());
        PaperSection paperSection = PaperSection.builder()
                .paperId(sectionAddDTO.getPaperId())
                .title(sectionAddDTO.getTitle())
                .remark(sectionAddDTO.getRemark())
                .sort(sort == null ? 1 : sort + 1)
                .createdAt(LocalDateTime.now())
                .updatedAt(LocalDateTime.now())
                .build();
        return paperSectionMapper.insertPaperSection(paperSection);
    }

    @Override
    public List<PaperSection> listByPaperId(Long paperId) {
        return paperSectionMapper.listByPaperId(paperId);
    }

    @Override
    public boolean updateSorts(List<SortUpdateDTO> sorts) {
        if (sorts == null || sorts.isEmpty()) {
            return true;
        }
        List<PaperSection> list = new ArrayList<>(sorts.size());
        for (SortUpdateDTO s : sorts) {
            PaperSection ps = PaperSection.builder()
                    .id(s.getId())
                    .sort(s.getSort())
                    .updatedAt(LocalDateTime.now())
                    .build();
            list.add(ps);
        }
        return this.updateBatchById(list);
    }
}




