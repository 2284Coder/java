package com.paper.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.paper.entity.PaperAuditLog;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface PaperAuditLogMapper extends BaseMapper<PaperAuditLog> {
}
