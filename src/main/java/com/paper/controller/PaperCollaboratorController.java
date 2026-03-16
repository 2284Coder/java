package com.paper.controller;

import com.paper.common.Result;
import com.paper.dto.CollaboratorAddDTO;
import com.paper.service.PaperCollaboratorService;
import com.paper.vo.PaperCollaboratorVO;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/papers/collaborators")
@RequiredArgsConstructor
public class PaperCollaboratorController {

    private final PaperCollaboratorService paperCollaboratorService;

    @PostMapping("/add")
    public Result<String> add(@RequestBody CollaboratorAddDTO dto) {
        paperCollaboratorService.add(dto);
        return Result.ok("添加成功");
    }

    @DeleteMapping("/delete/{id}")
    public Result<String> delete(@PathVariable Long id) {
        paperCollaboratorService.remove(id);
        return Result.ok("删除成功");
    }

    @GetMapping("/list")
    public Result<List<PaperCollaboratorVO>> list(@RequestParam Long paperId) {
        return Result.ok(paperCollaboratorService.listByPaperId(paperId));
    }
}
