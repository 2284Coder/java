package com.paper.vo;

import lombok.Data;

import java.util.List;

/**
 * @author yangxuejiao
 * @description Controller层->前端
 * @createDate 2026/2/1 12:03
 */
@Data
public class LoginVO {
    private String token;
    private Long userId;
    private String username;
    private List<String> roles;
}
