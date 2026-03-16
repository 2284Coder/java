package com.paper.controller;

import com.paper.common.Result;
import com.paper.common.UserHolder;
import com.paper.dto.SectionAddDTO;
import com.paper.dto.SortUpdateDTO;
import com.paper.entity.PaperSection;
import com.paper.entity.SysUser;
import com.paper.service.PaperCollaboratorService;
import com.paper.service.PaperSectionService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * @author yangxuejiao
 * @description 试卷大题选择
 * @createDate 2026/2/22 21:34
 */
@RestController
@RequestMapping("/api/sections")
@RequiredArgsConstructor
public class PaperSectionController {
    private final PaperSectionService paperSectionService;
    private final PaperCollaboratorService paperCollaboratorService;

    /**
     * 给某张试卷增加一个“大题”
     * @param dto
     * @return
     */
    @PostMapping("/add")
    public Result<Long> add(@RequestBody SectionAddDTO dto) {
        SysUser user = UserHolder.get();
        if (user == null) {
            return Result.fail(401, "未登录");
        }
        if (dto == null || dto.getPaperId() == null) {
            return Result.fail(400, "参数错误");
        }
        if (!paperCollaboratorService.canEditPaper(dto.getPaperId(), user.getId())) {
            return Result.fail(403, "无权限");
        }
        Long id = paperSectionService.insertPaperSection(dto);
        return Result.ok(id);
    }

    /**
     * 查询这个试卷的大题的题目列表
     */
    @GetMapping("/list")
    public Result<List<PaperSection>> list(@RequestParam Long paperId) {
        return Result.ok(paperSectionService.listByPaperId(paperId));
    }

    @PostMapping("/sort")
    public Result<String> updateSort(@RequestBody List<SortUpdateDTO> sorts) {
        SysUser user = UserHolder.get();
        if (user == null) {
            return Result.fail(401, "未登录");
        }
        if (sorts == null || sorts.isEmpty() || sorts.get(0) == null || sorts.get(0).getId() == null) {
            return Result.fail(400, "参数错误");
        }
        PaperSection first = paperSectionService.getById(sorts.get(0).getId());
        if (first == null) {
            return Result.fail(400, "参数错误");
        }
        if (!paperCollaboratorService.canEditPaper(first.getPaperId(), user.getId())) {
            return Result.fail(403, "无权限");
        }
        paperSectionService.updateSorts(sorts);
        return Result.ok("排序更新成功");
    }
}
