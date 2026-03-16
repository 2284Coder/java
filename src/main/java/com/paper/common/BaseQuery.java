package com.paper.common;

import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@NoArgsConstructor
@Data
public class BaseQuery implements java.io.Serializable {

    protected int pageNumber = 1;
    protected int pageSize = 20;
    protected int offset = 0;
    protected int limit = pageSize;

    // 计算分页时的偏移量
    public int getOffset() {
        return (pageNumber - 1) * pageSize;
    }

    // 计算分页的限制条数
    public int getLimit() {
        return pageSize;
    }
}