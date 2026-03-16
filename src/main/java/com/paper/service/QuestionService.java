package com.paper.service;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.IService;
import com.paper.common.PageQueryResult;
import com.paper.dto.QuestionQueryDTO;
import com.paper.entity.Question;

import java.util.List;

/**
* @author yangxuejiao
* @description 针对表【question】的数据库操作Service
* @createDate 2026-02-20 16:45:00
*/
public interface QuestionService extends IService<Question> {

    /**
     * 分页查询 + 筛选
     */
    PageQueryResult<Question> queryQuestionList(QuestionQueryDTO dto);

}
