package com.paper.common;

import com.paper.entity.SysUser;

/**
 * @author yangxuejiao
 * @description
 * @createDate 2026/2/22 17:15
 */

public class UserHolder {

    private static final ThreadLocal<SysUser> USER_HOLDER = new ThreadLocal<>();

    public static SysUser get() {
        return USER_HOLDER.get();
    }

    public static void set(SysUser user) {
        USER_HOLDER.set(user);
    }

    public static void clear() {
        USER_HOLDER.remove();
    }

}
