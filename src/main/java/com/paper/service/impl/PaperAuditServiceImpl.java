package com.paper.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.paper.common.UserHolder;
import com.paper.dto.AuditActionDTO;
import com.paper.dto.SubmitAuditDTO;
import com.paper.entity.Paper;
import com.paper.entity.PaperAuditLog;
import com.paper.entity.SysUser;
import com.paper.mapper.PaperAuditLogMapper;
import com.paper.service.PaperAuditService;
import com.paper.service.PaperCollaboratorService;
import com.paper.service.PaperService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class PaperAuditServiceImpl implements PaperAuditService {

    private final PaperService paperService;
    private final PaperAuditLogMapper paperAuditLogMapper;
    private final PaperCollaboratorService paperCollaboratorService;

    private boolean isDirector() {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        if (auth == null || auth.getAuthorities() == null) {
            return false;
        }
        return auth.getAuthorities().stream().anyMatch(a -> "ROLE_DIRECTOR".equals(a.getAuthority()));
    }

    private void addLog(Long paperId, Integer from, Integer to, String action, String remark, SysUser operator) {
        PaperAuditLog log = new PaperAuditLog();
        log.setPaperId(paperId);
        log.setFromStatus(from);
        log.setToStatus(to);
        log.setAction(action);
        log.setRemark(remark);
        if (operator != null) {
            log.setOperatorId(operator.getId());
            log.setOperatorName(operator.getUsername());
        }
        log.setCreatedAt(LocalDateTime.now());
        paperAuditLogMapper.insert(log);
    }

    @Override
    @Transactional
    public void submit(SubmitAuditDTO dto) {
        SysUser operator = UserHolder.get();
        if (operator == null) {
            throw new IllegalStateException("未登录");
        }

        if (dto == null || dto.getPaperId() == null || dto.getReviewerId() == null) {
            throw new IllegalArgumentException("参数错误");
        }

        Long paperId = dto.getPaperId();

        Paper paper = paperService.getById(paperId);
        if (paper == null) {
            throw new IllegalArgumentException("试卷不存在");
        }

        if (!paperCollaboratorService.canEditPaper(paperId, operator.getId())
                && (paper.getCreatorId() == null || !paper.getCreatorId().equals(operator.getId()))) {
            throw new IllegalStateException("无权限");
        }

        if (paper.getStatus() != null && paper.getStatus() == 3) {
            return;
        }

        if (paper.getStatus() != null) {
            int st = paper.getStatus();
            if (!(st == 1 || st == 2 || st == 5)) {
                throw new IllegalStateException("当前状态不可提交审核");
            }
        }

        Integer from = paper.getStatus();
        paper.setStatus(3);
        paper.setReviewerId(dto.getReviewerId());
        paper.setUpdatedAt(LocalDateTime.now());
        paperService.updateById(paper);
        addLog(paperId, from, 3, "SUBMIT", null, operator);
    }

    @Override
    @Transactional
    public void approve(AuditActionDTO dto) {
        SysUser operator = UserHolder.get();
        if (operator == null) {
            throw new IllegalStateException("未登录");
        }
        if (dto == null || dto.getPaperId() == null) {
            throw new IllegalArgumentException("参数错误");
        }
        Paper paper = paperService.getById(dto.getPaperId());
        if (paper == null) {
            throw new IllegalArgumentException("试卷不存在");
        }

        if (!isDirector()) {
            if (paper.getReviewerId() == null || !paper.getReviewerId().equals(operator.getId())) {
                throw new IllegalStateException("无权限");
            }
        }

        if (paper.getStatus() == null || paper.getStatus() != 3) {
            throw new IllegalStateException("当前状态不可审核");
        }

        Integer from = paper.getStatus();
        paper.setStatus(4);
        paper.setUpdatedAt(LocalDateTime.now());
        paperService.updateById(paper);
        addLog(dto.getPaperId(), from, 4, "APPROVE", dto.getRemark(), operator);
    }

    @Override
    @Transactional
    public void reject(AuditActionDTO dto) {
        SysUser operator = UserHolder.get();
        if (operator == null) {
            throw new IllegalStateException("未登录");
        }
        if (dto == null || dto.getPaperId() == null) {
            throw new IllegalArgumentException("参数错误");
        }
        Paper paper = paperService.getById(dto.getPaperId());
        if (paper == null) {
            throw new IllegalArgumentException("试卷不存在");
        }

        if (!isDirector()) {
            if (paper.getReviewerId() == null || !paper.getReviewerId().equals(operator.getId())) {
                throw new IllegalStateException("无权限");
            }
        }

        if (paper.getStatus() == null || paper.getStatus() != 3) {
            throw new IllegalStateException("当前状态不可审核");
        }

        Integer from = paper.getStatus();
        paper.setStatus(5);
        paper.setUpdatedAt(LocalDateTime.now());
        paperService.updateById(paper);
        addLog(dto.getPaperId(), from, 5, "REJECT", dto.getRemark(), operator);
    }

    @Override
    public List<PaperAuditLog> listLogs(Long paperId) {
        return paperAuditLogMapper.selectList(new LambdaQueryWrapper<PaperAuditLog>()
                .eq(PaperAuditLog::getPaperId, paperId)
                .orderByDesc(PaperAuditLog::getId));
    }
}
