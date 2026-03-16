package com.paper.controller;

/**
 * @author yangxuejiao
 * @description 测试接口
 * @createDate 2026/1/29 01:26
 */

import com.paper.common.Result;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@Tag(name = "测试接口")
@RestController
public class TestController {

    @GetMapping("/api/ping")
    public Result<String> ping() {
        return Result.ok("pong");
    }
}