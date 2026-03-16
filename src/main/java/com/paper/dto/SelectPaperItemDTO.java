package com.paper.dto;

import com.baomidou.mybatisplus.annotation.TableField;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

/**
 * @author yangxuejiao
 * @description 选择试卷题目
 * @createDate 2026/2/23 20:39
 */
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class SelectPaperItemDTO {
    /**
     * 题目关联记录主键ID，自增
     */
    private Long id;

    /**
     * 关联题库题目ID，外键关联question.id
     */
    private Long questionId;

    /**
     * 该题目在本试卷中的分值，可覆盖题库默认分值
     */
    private Integer score;

    /**
     * 题目排序号，控制大题内题目展示顺序
     */
    private Integer sort;

    /**
     * 题目名称
     */
    private String stem;

    /**
     * 题型
     */
    private Integer type;

    /**
     * 选项JSON
     */
    private String options;

    /**
     * 答案
     */
    private String answer;

    /**
     * 解析
     */
    private String analysis;

}
