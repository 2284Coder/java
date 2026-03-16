package com.paper.dto;

import com.paper.common.BaseQuery;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.stereotype.Service;

/**
 * @author yangxuejiao
 * @description
 * @createDate 2026/2/20 16:23
 */
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class QuestionQueryDTO extends BaseQuery {
    private Long subjectId;
    private Long chapterId;

    private Integer type;        // 题型
    private Integer difficulty;  // 难度
    private Integer status;      // 状态：1启用 0禁用

    private String keyword;      // 题干模糊搜索
    private String source;       // 来源模糊搜索（可选）

}
