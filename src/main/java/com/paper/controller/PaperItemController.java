package com.paper.controller;

import com.paper.common.Result;
import com.paper.common.UserHolder;
import com.paper.dto.ItemAddDTO;
import com.paper.dto.SelectPaperItemDTO;
import com.paper.dto.SortUpdateDTO;
import com.paper.entity.PaperItem;
import com.paper.entity.SysUser;
import com.paper.service.PaperCollaboratorService;
import com.paper.service.PaperItemService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * @author yangxuejiao
 * @description 添加题目请求
 * @createDate 2026/2/23 00:40
 */
@RestController
@RequestMapping("/api/paper/item")
@RequiredArgsConstructor
public class PaperItemController {
    private final PaperItemService paperItemService;
    private final PaperCollaboratorService paperCollaboratorService;

    @PostMapping("/add")
    public Result<Integer> add(@RequestBody ItemAddDTO dto) {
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
        Integer result = paperItemService.addPaperItemQuestions(dto);
        if (result == -1) {
            return Result.fail(500, "该题已经存在于大题中");
        }
        return Result.ok(result);
    }

    @GetMapping("/list")
    public Result<List<SelectPaperItemDTO>> list(@RequestParam Long paperId, @RequestParam Long sectionId) {
        List<SelectPaperItemDTO> list = paperItemService.getItems(paperId, sectionId);
        return Result.ok(list);
    }

    @DeleteMapping("/delete/{id}")
    public Result<String> delete(@PathVariable Long id) {
        SysUser user = UserHolder.get();
        if (user == null) {
            return Result.fail(401, "未登录");
        }
        PaperItem item = paperItemService.getById(id);
        if (item == null) {
            return Result.ok("删除成功");
        }
        if (!paperCollaboratorService.canEditPaper(item.getPaperId(), user.getId())) {
            return Result.fail(403, "无权限");
        }
        paperItemService.removeById(id);
        return Result.ok("删除成功");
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
        PaperItem first = paperItemService.getById(sorts.get(0).getId());
        if (first == null) {
            return Result.fail(400, "参数错误");
        }
        if (!paperCollaboratorService.canEditPaper(first.getPaperId(), user.getId())) {
            return Result.fail(403, "无权限");
        }
        paperItemService.updateSorts(sorts);
        return Result.ok("排序更新成功");
    }

}
