package com.paper.config.security;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.nio.charset.StandardCharsets;
import java.util.Date;
import java.util.List;

/**
 * @author yangxuejiao
 * @description
 * @createDate 2026/1/29 22:43
 */
@Component
public class JwtUtil {

    @Value("${app.jwt.secret}")
    private String secret;

    @Value("${app.jwt.expireSeconds}")
    private long expireSeconds;

    public String generateToken(Long userId, String username, List<String> roles) {
        Date now = new Date();
        // 计算过期时间点 = 当前时间 + 配置的秒数
        Date exp = new Date(now.getTime() + expireSeconds * 1000);

        return Jwts.builder()
                // 1. 设置标准字段 Subject (通常放用户名或唯一标识)
                .setSubject(username)
                // 2. 设置自定义荷载 (Claims)
                .claim("uid", userId)      // 放入用户ID
                .claim("roles", roles)     // 放入用户角色/权限列表
                // 3. 设置生成时间 (Issued At)
                .setIssuedAt(now)
                // 4. 设置过期时间 (Expiration)
                .setExpiration(exp)
                // 5. 签名 (这是核心安全保障)
                // 使用 HMAC-SHA256 算法，配合你的 secret 密钥进行加密签名
                .signWith(Keys.hmacShaKeyFor(secret.getBytes(StandardCharsets.UTF_8)), SignatureAlgorithm.HS256)
                // 6. 压缩生成最终的 String
                .compact();
    }

    public Claims parse(String token) {
        return Jwts.parserBuilder()
                // 1. 设置签名密钥 (必须和生成时用的密钥完全一致)
                .setSigningKey(Keys.hmacShaKeyFor(secret.getBytes(StandardCharsets.UTF_8)))
                .build()
                // 2. 解析 Token
                .parseClaimsJws(token) // 如果签名不对或 Token 已过期，这里会抛出异常
                // 3. 获取 Token 里的数据 (Body 部分)
                .getBody();
    }
}
