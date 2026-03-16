package com.paper.common;

import lombok.NoArgsConstructor;

import java.util.List;

/**
 * @author yangxuejiao
 * @description
 * @createDate 2026/2/20 17:28
 */
//@ApiModel(value = "分页查询结果", description = "分页查询结果")
@NoArgsConstructor
public class PageQueryResult<T> implements java.io.Serializable {
    //    @ApiModelProperty(value = "分页数据",notes = "分页数据")
    private List<T> records;   // 分页数据
    //    @ApiModelProperty(value = "总记录数",notes = "总记录数")
    private int totalCount;    // 总记录数

    public PageQueryResult(List<T> records, int totalCount) {
        this.records = records;
        this.totalCount = totalCount;
    }

    public List<T> getRecords() {
        return records;
    }

    public void setRecords(List<T> records) {
        this.records = records;
    }

    public int getTotalCount() {
        return totalCount;
    }

    public void setTotalCount(int totalCount) {
        this.totalCount = totalCount;
    }
}