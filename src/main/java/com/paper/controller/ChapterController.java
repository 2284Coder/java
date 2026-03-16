package com.paper.controller;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.paper.common.Result;
import com.paper.entity.Chapter;
import com.paper.service.ChapterService;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * @author yangxuejiao
 * @description
 * @createDate 2026/2/1 19:42
 */
@RestController
@RequestMapping("/api/chapters")
@AllArgsConstructor
public class ChapterController {

    private final ChapterService chapterService;

    /**
     * 1）按学科查询章节列表
     * GET /api/chapters?subjectId=1
     */
    @GetMapping("/list")
    public Result<List<Chapter>> list(@RequestParam Long subjectId) {
        List<Chapter> list = chapterService.list(
                new LambdaQueryWrapper<Chapter>()
                        .eq(Chapter::getSubjectId, subjectId)
                        .orderByAsc(Chapter::getSortNo)
                        .orderByDesc(Chapter::getId)
        );
        return Result.ok(list);
    }

    /**
     * 2）新增章节
     */
    @PostMapping("/add")
    public Result<String> add(@RequestBody Chapter chapter) {
        chapter.setId(null);
        chapterService.save(chapter);
        return Result.ok("新增章节成功");
    }

    @PutMapping("/update/{id}")
    public Result<String> update(@PathVariable Long id, @RequestBody Chapter chapter) {
        chapter.setId(id);
        chapterService.updateById(chapter);
        return Result.ok("更新章节成功");
    }

    /**
     * 3）删除章节（逻辑删除）
     */
    @DeleteMapping("/delete/{id}")
    public Result<String> delete(@PathVariable Long id) {
        chapterService.removeById(id);
        return Result.ok("删除章节成功");
    }
}