package com.paper.controller;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.paper.common.Result;
import com.paper.entity.SysUser;
import com.paper.mapper.SysUserMapper;
import com.paper.vo.UserSimpleVO;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
public class SysUserController {

    private final SysUserMapper sysUserMapper;

    @GetMapping("/list")
    public Result<List<UserSimpleVO>> list(@RequestParam(required = false) String keyword) {
        LambdaQueryWrapper<SysUser> qw = new LambdaQueryWrapper<SysUser>()
                .eq(SysUser::getDeleted, 0)
                .eq(SysUser::getEnabled, 1)
                .orderByDesc(SysUser::getId);

        if (keyword != null && !keyword.isBlank()) {
            qw.and(w -> w.like(SysUser::getUsername, keyword).or().like(SysUser::getNickname, keyword));
        }

        List<SysUser> users = sysUserMapper.selectList(qw);
        List<UserSimpleVO> list = users.stream().map(u -> {
            UserSimpleVO vo = new UserSimpleVO();
            vo.setId(u.getId());
            vo.setUsername(u.getUsername());
            vo.setNickname(u.getNickname());
            return vo;
        }).collect(Collectors.toList());
        return Result.ok(list);
    }
}
