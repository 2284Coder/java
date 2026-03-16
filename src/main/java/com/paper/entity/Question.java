package com.paper.entity;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class Question {

    private Long id;

    private Long subjectId;

    private Long chapterId;

    /**
     * 题型：1单选 2多选 3判断 4简答
     */
    private Integer type;

    /**
     * 难度：1简单 2中等 3困难
     */
    private Integer difficulty;

    /**
     * 题干
     */
    private String stem;

    /**
     * 选项 JSON 字符串
     * 例：["A.xxx","B.xxx","C.xxx","D.xxx"]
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

    /**
     * 题目来源/出处
     */
    private String source;

    /**
     * 分值
     */
    private Integer score;

    /**
     * 状态：1启用 0禁用
     */
    private Integer status;

    /**
     * 创建人ID（教师ID）
     */
    private Long creatorId;

    /**
     * 被使用次数
     */
    private Integer usedCount;

    /**
     * 答对次数
     */
    private Integer correctCount;

    /**
     * 排序字段
     */
    private Integer sort;

    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;

    private Integer deleted = 0;
}