package com.paper.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.Date;

import lombok.Builder;
import lombok.Builder.Default;
import lombok.Data;

/**
 * 试卷题目关联表，将题库题目挂载到试卷具体大题中
 * @TableName paper_item
 */
@TableName(value ="paper_item")
@Data
@Builder
public class PaperItem implements Serializable {
    /**
     * 题目关联记录主键ID，自增
     */
    @TableId(type = IdType.AUTO)
    private Long id;

    /**
     * 关联试卷ID，外键关联paper.id
     */
    private Long paperId;

    /**
     * 关联大题ID，外键关联paper_section.id
     */
    private Long sectionId;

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
     * 创建时间，自动生成
     */
    private LocalDateTime createdAt;

    /**
     * 更新时间，自动刷新
     */
    private LocalDateTime updatedAt;

    /**
     * 逻辑删除标识：0=未删除 1=已删除
     */
    @Default
    private Integer deleted = 0;

    @TableField(exist = false)
    private static final long serialVersionUID = 1L;

}