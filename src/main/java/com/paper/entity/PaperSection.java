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
 * 试卷大题表，存储试卷的大题结构
 * @TableName paper_section
 */
@TableName(value ="paper_section")
@Data
@Builder
public class PaperSection implements Serializable {
    /**
     * 大题主键ID，自增
     */
    @TableId(type = IdType.AUTO)
    private Long id;

    /**
     * 关联试卷ID，外键关联paper.id
     */
    private Long paperId;

    /**
     * 大题标题（必填），如：一、单选题 二、多选题
     */
    private String title;

    /**
     * 大题备注，可选，如：本大题共10题，每题2分
     */
    private String remark;

    /**
     * 大题排序号，控制试卷中大题展示顺序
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