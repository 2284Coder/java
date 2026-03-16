package com.paper.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.paper.common.PageQueryResult;
import com.paper.dto.QuestionQueryDTO;
import com.paper.entity.Question;
import com.paper.mapper.QuestionMapper;
import com.paper.service.QuestionService;
import lombok.AllArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
* @author yangxuejiao
* @description 针对表【question】的数据库操作Service实现
* @createDate 2026-02-20 16:45:00
*/
@Service
@RequiredArgsConstructor
public class QuestionServiceImpl extends ServiceImpl<QuestionMapper, Question> implements QuestionService{

    private final QuestionMapper questionMapper;

    @Override
    public PageQueryResult<Question> queryQuestionList(QuestionQueryDTO dto) {
        List<Question> questionList = questionMapper.getQueryQuestionList(dto);
        Integer totalCount = questionMapper.getQueryQuestionCount(dto);
        PageQueryResult<Question> result = new PageQueryResult<>(questionList, totalCount);
        return result;
    }
}




