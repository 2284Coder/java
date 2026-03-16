package com.paper.controller;

import com.paper.common.PageQueryResult;
import com.paper.common.Result;
import com.paper.common.UserHolder;
import com.paper.dto.PaperCreateDTO;
import com.paper.dto.PaperQueryDTO;
import com.paper.dto.PaperUpdateDTO;
import com.paper.entity.Paper;
import com.paper.entity.SysUser;
import com.paper.service.PaperCollaboratorService;
import com.paper.service.PaperService;
import com.paper.vo.PaperListVO;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;

/**
 * @author yangxuejiao
 * @description 创建试卷接口
 * @createDate 2026/2/22 21:02
 */
@RestController
@RequestMapping("/api/papers")
@RequiredArgsConstructor
public class PaperController {
    private final PaperService paperService;
    private final PaperCollaboratorService paperCollaboratorService;

    @PostMapping("/add")
    public Result<Long> add(@RequestBody PaperCreateDTO dto) {
        SysUser user = UserHolder.get();
        Paper paper = new Paper();
        paper.setName(dto.getName());
        paper.setDescription(dto.getDescription());
        paper.setCreatorId(user.getId());
        paper.setTotalScore(dto.getTotalScore() == null ? 0 : dto.getTotalScore());
        paper.setStatus(dto.getStatus() == null ? 1 : dto.getStatus());
        paper.setCreatedAt(LocalDateTime.now());
        paper.setUpdatedAt(LocalDateTime.now());
        paperService.save(paper);
        return Result.ok(paper.getId());
    }

    @PostMapping("/page")
    public Result<PageQueryResult<PaperListVO>> page(@RequestBody PaperQueryDTO dto) {
        return Result.ok(paperService.page(dto));
    }

    @GetMapping("/detail/{id}")
    public Result<PaperListVO> detail(@PathVariable Long id) {
        return Result.ok(paperService.detail(id));
    }

    @PutMapping("/update")
    public Result<String> update(@RequestBody PaperUpdateDTO dto) {
        SysUser user = UserHolder.get();
        if (user == null) {
            return Result.fail(401, "未登录");
        }
        if (dto == null || dto.getId() == null) {
            return Result.fail(400, "参数错误");
        }
        if (!paperCollaboratorService.canEditPaper(dto.getId(), user.getId())) {
            return Result.fail(403, "无权限");
        }
        Paper paper = new Paper();
        paper.setId(dto.getId());
        paper.setName(dto.getName());
        paper.setDescription(dto.getDescription());
        paper.setTotalScore(dto.getTotalScore());
        paper.setStatus(dto.getStatus());
        paper.setUpdatedAt(LocalDateTime.now());
        paperService.updateById(paper);
        return Result.ok("更新成功");
    }

    @DeleteMapping("/delete/{id}")
    public Result<String> delete(@PathVariable Long id) {
        SysUser user = UserHolder.get();
        if (user == null) {
            return Result.fail(401, "未登录");
        }
        if (!paperCollaboratorService.canManagePaper(id, user.getId())) {
            return Result.fail(403, "无权限");
        }
        paperService.removeById(id);
        return Result.ok("删除成功");
    }

    @GetMapping("/perm")
    public Result<Boolean> canEdit(@RequestParam Long paperId) {
        SysUser user = UserHolder.get();
        if (user == null) {
            return Result.fail(401, "未登录");
        }
        return Result.ok(paperCollaboratorService.canEditPaper(paperId, user.getId()));
    }
}
