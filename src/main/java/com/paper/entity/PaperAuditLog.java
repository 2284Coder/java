package com.paper.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@TableName("paper_audit_log")
public class PaperAuditLog {

    @TableId(type = IdType.AUTO)
    private Long id;

    private Long paperId;

    private Integer fromStatus;

    private Integer toStatus;

    private String action;

    private String remark;

    private Long operatorId;

    private String operatorName;

    private LocalDateTime createdAt;
}
