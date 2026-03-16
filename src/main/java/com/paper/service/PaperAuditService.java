package com.paper.service;

import com.paper.dto.AuditActionDTO;
import com.paper.dto.SubmitAuditDTO;
import com.paper.entity.PaperAuditLog;

import java.util.List;

public interface PaperAuditService {

    void submit(SubmitAuditDTO dto);

    void approve(AuditActionDTO dto);

    void reject(AuditActionDTO dto);

    List<PaperAuditLog> listLogs(Long paperId);
}
