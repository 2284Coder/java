package com.paper.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.paper.common.PageQueryResult;
import com.paper.dto.PaperQueryDTO;
import com.paper.entity.Paper;
import com.paper.service.PaperService;
import com.paper.mapper.PaperMapper;
import com.paper.vo.PaperListVO;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;

/**
* @author yangxuejiao
* @description 针对表【paper(试卷主表，存储试卷基础信息)】的数据库操作Service实现
* @createDate 2026-02-22 19:54:05
*/
@Service
@RequiredArgsConstructor
public class PaperServiceImpl extends ServiceImpl<PaperMapper, Paper>
    implements PaperService {

    private final PaperMapper paperMapper;

    @Override
    public PageQueryResult<PaperListVO> page(PaperQueryDTO dto) {
        List<PaperListVO> records = paperMapper.selectPaperList(dto);
        Integer totalCount = paperMapper.countPaperList(dto);
        return new PageQueryResult<>(records, totalCount == null ? 0 : totalCount);
    }

    @Override
    public PaperListVO detail(Long id) {
        return paperMapper.selectPaperDetail(id);
    }

}




