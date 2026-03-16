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
 * 
 * @TableName chapter
 */
@TableName(value ="chapter")
@Data
public class Chapter implements Serializable {
    @TableId(type = IdType.AUTO)
    private Long id;

    private Long subjectId;

    private String name;

    private Integer sortNo;

    private LocalDateTime createTime;

    private LocalDateTime updateTime;

    private Integer deleted = 0;

    @TableField(exist = false)
    private static final long serialVersionUID = 1L;

}