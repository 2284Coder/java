package com.paper.config.security;

import com.paper.common.UserHolder;
import com.paper.entity.SysUser;
import io.jsonwebtoken.Claims;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import org.springframework.stereotype.Component;
import org.springframework.util.StringUtils;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.util.List;
import java.util.stream.Collectors;

/**
 * @author yangxuejiao
 * @description 过滤器
 * @createDate 2026/1/29 23:08
 */
@Component
public class JwtAuthFilter extends OncePerRequestFilter {

    private final JwtUtil jwtUtil;

    public JwtAuthFilter(JwtUtil jwtUtil) {
        this.jwtUtil = jwtUtil;
    }

    @Override
    protected void doFilterInternal(HttpServletRequest request,
                                    HttpServletResponse response,
                                    FilterChain filterChain) throws ServletException, IOException {

        String auth = request.getHeader("Authorization");

        if (StringUtils.hasText(auth) && auth.startsWith("Bearer ")) {
            String token = auth.substring(7);

            try {
                Claims claims = jwtUtil.parse(token);

                Long uid = claims.get("uid", Long.class);
                String username = claims.getSubject();
                List<String> roles = claims.get("roles", List.class);

                if (uid != null && roles != null) {
                    var authorities = roles.stream()
                            .map(r -> new SimpleGrantedAuthority("ROLE_" + r))
                            .collect(Collectors.toList());

                    var authentication = new UsernamePasswordAuthenticationToken(
                            new LoginUser(uid, username, roles),
                            null,
                            authorities
                    );
                    SecurityContextHolder.getContext().setAuthentication(authentication);

                    SysUser user = new SysUser();
                    user.setId(uid);
                    user.setUsername(username);
                    UserHolder.set(user);

                    System.out.println("JWT解析成功，uid=" + uid + ", username=" + username);
                }

            } catch (Exception e) {
                System.out.println("JWT解析失败：" + e.getMessage());
            }
        }

        try {
            filterChain.doFilter(request, response);
        } finally {
            UserHolder.clear();
        }
    }
}
