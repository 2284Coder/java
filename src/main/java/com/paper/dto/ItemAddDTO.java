package com.paper.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @author yangxuejiao
 * @description 添加题目到大题前端的请求
 * @createDate 2026/2/23 00:18
 */
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class ItemAddDTO {
    private Long paperId;
    private Long sectionId;
    private Long questionId;
    private Integer score; // 可选，不传就用题库默认
}
