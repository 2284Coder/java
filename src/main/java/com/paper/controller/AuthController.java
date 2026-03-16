package com.paper.controller;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.paper.common.Result;
import com.paper.config.security.JwtAuthFilter;
import com.paper.config.security.JwtUtil;
import com.paper.config.security.LoginUser;
import com.paper.dto.LoginDTO;
import com.paper.entity.SysUser;
import com.paper.mapper.SysUserMapper;
import com.paper.mapper.UserAuthMapper;
import com.paper.vo.LoginVO;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * @author yangxuejiao
 * @description
 * @createDate 2026/2/1 12:06
 */
@RestController
@RequestMapping("/api/auth")
@AllArgsConstructor
public class AuthController {
    private final SysUserMapper sysUserMapper;
    private final UserAuthMapper userAuthMapper;
    private final JwtUtil jwtUtil;
    private final PasswordEncoder passwordEncoder;

    @PostMapping("/login")
    public Result<LoginVO> login(@Valid @RequestBody LoginDTO loginDto) {
        SysUser user = sysUserMapper.selectOne(new LambdaQueryWrapper<SysUser>()
                .eq(SysUser::getUsername, loginDto.getUsername())
                .eq(SysUser::getDeleted, 0)
                .last("limit 1"));

        if(user == null || user.getEnabled() == 0) {
            return Result.fail(401, "用户不存在");
        }
        if(!passwordEncoder.matches(loginDto.getPassword(), user.getPassword())) {
            return Result.fail(401, "账号或密码错误");
        }

        List<String> roles = userAuthMapper.selectRoleCodeByUserId(user.getId());
        String token = jwtUtil.generateToken(user.getId(), user.getUsername(), roles);

        LoginVO loginVO = new LoginVO();
        loginVO.setToken(token);
        loginVO.setUserId(user.getId());
        loginVO.setUsername(user.getUsername());
        loginVO.setRoles(roles);
        return Result.ok(loginVO);
    }

    @GetMapping("/me")
    public Result<LoginVO> me(HttpServletRequest request) {

        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        if (auth == null || auth.getPrincipal() == null || !(auth.getPrincipal() instanceof LoginUser)) {
            return Result.fail(401, "未登录");
        }

        LoginUser loginUser = (LoginUser) auth.getPrincipal();

        LoginVO vo = new LoginVO();
        vo.setUserId(loginUser.getId());
        vo.setUsername(loginUser.getUsername());
        vo.setRoles(loginUser.getRoles());
        return Result.ok(vo);
    }
}
