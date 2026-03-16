package com.paper.controller;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.paper.common.Result;
import com.paper.entity.Subject;
import com.paper.service.SubjectService;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * @author yangxuejiao
 * @description
 * @createDate 2026/2/1 16:15
 */
@RestController
@RequestMapping("/api/subjects")
@AllArgsConstructor
public class SubjectController {

    private final SubjectService subjectService;

    @GetMapping("/list")
    public Result<List<Subject>> list() {
        List<Subject> list = subjectService.list(
                new LambdaQueryWrapper<Subject>()
                        .orderByDesc(Subject::getId)
        );
        return Result.ok(list);
    }

    @PutMapping("/update/{id}")
    public Result<String> update(@PathVariable Long id, @RequestBody Subject subject) {
        subject.setId(id);
        subjectService.updateById(subject);
        return Result.ok("更新成功");
    }

    @PostMapping("/add")
    public Result<String> add(@RequestBody Subject subject) {
        subjectService.save(subject);
        return Result.ok("新增成功");
    }

    @DeleteMapping("/delete/{id}")
    public Result<String> delete(@PathVariable Long id) {
        subjectService.removeById(id);
        return Result.ok("删除成功");
    }
}
