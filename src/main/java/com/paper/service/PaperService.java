package com.paper.service;

import com.paper.common.PageQueryResult;
import com.paper.dto.PaperQueryDTO;
import com.paper.vo.PaperListVO;
import com.paper.entity.Paper;
import com.baomidou.mybatisplus.extension.service.IService;

/**
* @author yangxuejiao
* @description 针对表【paper(试卷主表，存储试卷基础信息)】的数据库操作Service
* @createDate 2026-02-22 19:54:05
*/
public interface PaperService extends IService<Paper> {

    PageQueryResult<PaperListVO> page(PaperQueryDTO dto);

    PaperListVO detail(Long id);

}
