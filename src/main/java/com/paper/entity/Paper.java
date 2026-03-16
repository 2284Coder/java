package com.paper.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.Date;
import lombok.Data;

/**
 * 试卷主表，存储试卷基础信息
 * @TableName paper
 */
@TableName(value ="paper")
@Data
public class Paper implements Serializable {
    /**
     * 试卷主键ID，自增
     */
    @TableId(type = IdType.AUTO)
    private Long id;

    /**
     * 试卷名称（必填），如：2026年Java期末测试卷
     */
    private String name;

    /**
     * 试卷描述，可选，如：本试卷涵盖Java基础、Spring框架等知识点
     */
    private String description;

    /**
     * 试卷总分，需手动计算或程序汇总paper_item的score字段
     */
    private Integer totalScore;

    /**
     * 试卷状态：1=草稿 2=已发布 3=已停用 4=已归档
     */
    private Integer status;

    /**
     * 创建人ID，关联用户表
     */
    private Long creatorId;

    /**
     * 审核人ID（送审时指定）
     */
    private Long reviewerId;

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
    private Integer deleted = 0;

    @TableField(exist = false)
    private static final long serialVersionUID = 1L;
}