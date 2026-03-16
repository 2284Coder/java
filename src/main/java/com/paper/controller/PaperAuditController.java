package com.paper.controller;

import com.paper.common.Result;
import com.paper.dto.AuditActionDTO;
import com.paper.dto.SubmitAuditDTO;
import com.paper.entity.PaperAuditLog;
import com.paper.service.PaperAuditService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/papers/audit")
@RequiredArgsConstructor
public class PaperAuditController {

    private final PaperAuditService paperAuditService;

    @PostMapping("/submit")
    public Result<String> submit(@RequestBody SubmitAuditDTO dto) {
        paperAuditService.submit(dto);
        return Result.ok("提交成功");
    }

    @PostMapping("/approve")
    public Result<String> approve(@RequestBody AuditActionDTO dto) {
        paperAuditService.approve(dto);
        return Result.ok("审核通过");
    }

    @PostMapping("/reject")
    public Result<String> reject(@RequestBody AuditActionDTO dto) {
        paperAuditService.reject(dto);
        return Result.ok("已驳回");
    }

    @GetMapping("/logs")
    public Result<List<PaperAuditLog>> logs(@RequestParam Long paperId) {
        return Result.ok(paperAuditService.listLogs(paperId));
    }
}
