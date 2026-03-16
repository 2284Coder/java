package com.paper.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.paper.dto.QuestionQueryDTO;
import com.paper.entity.Question;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

/**
* @author yangxuejiao
* @description 针对表【question】的数据库操作Mapper
* @createDate 2026-02-20 18:12:39
* @Entity generator.domain.Question
*/
@Mapper
public interface QuestionMapper extends BaseMapper<Question> {

    int deleteByPrimaryKey(Long id);

    int insert(Question record);

    int insertSelective(Question record);

    Question selectByPrimaryKey(Long id);

    int updateByPrimaryKeySelective(Question record);

    int updateByPrimaryKey(Question record);

    /*
    * 分页查询 + 筛选
    * 根据QuestionQueryDTO条件查询题目
     */
    List<Question> getQueryQuestionList(QuestionQueryDTO questionQueryDTO);

    /*
    * 根据筛选题熬煎查询题目数量
     */
    Integer getQueryQuestionCount(QuestionQueryDTO dto);
}
