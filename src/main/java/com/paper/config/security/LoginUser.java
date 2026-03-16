package com.paper.config.security;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.util.List;

/**
 * @author yangxuejiao
 * @description
 * @createDate 2026/1/29 23:26
 */
@Data
@AllArgsConstructor
public class LoginUser {
    private Long id;
    private String username;
    private List<String> roles;
}
