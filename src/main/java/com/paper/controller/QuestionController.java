package com.paper.controller;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.paper.common.BaseQuery;
import com.paper.common.PageQueryResult;
import com.paper.common.Result;
import com.paper.common.UserHolder;
import com.paper.dto.QuestionQueryDTO;
import com.paper.entity.Question;
import com.paper.entity.SysUser;
import com.paper.service.QuestionService;
import lombok.AllArgsConstructor;
import org.apache.catalina.User;
import org.apache.catalina.security.SecurityUtil;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;

/**
 * @author yangxuejiao
 * @description
 * @createDate 2026/2/20 16:32
 */
@RestController
@RequestMapping("/api/question")
@AllArgsConstructor
public class QuestionController {

    private final QuestionService questionService;

    /**
     * 分页查询 + 筛选
     */
    @PostMapping("/page")
    public Result<PageQueryResult<Question>> page(@RequestBody QuestionQueryDTO dto) {
        return Result.ok(questionService.queryQuestionList(dto));
    }

    /**
     * 新增题目
     */
    @PostMapping("/add")
    public Result<String> add(@RequestBody Question question) {
        SysUser user = UserHolder.get();
        if(user == null) {
            return Result.fail(401,"未登录或登录已失效");
        }
        question.setCreatorId(user.getId());
        question.setCreatedAt(LocalDateTime.now());
        question.setUpdatedAt(LocalDateTime.now());
        questionService.save(question);
        return Result.ok("新增题目成功");
    }

    /**
     * 修改题目
     */
    @PutMapping("/update")
    public Result<String> update(@RequestBody Question question) {
        question.setUpdatedAt(LocalDateTime.now());
        questionService.updateById(question);
        return Result.ok("修改题目成功");
    }

    /**
     * 删除题目（逻辑删除）
     */
    @DeleteMapping("/delete/{id}")
    public Result<String> delete(@PathVariable Long id) {
        questionService.removeById(id);
        return Result.ok("删除题目成功");
    }
}
