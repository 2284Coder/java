package com.paper.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @author yangxuejiao
 * @description 创建试卷请求参数
 * @createDate 2026/2/22 21:00
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class PaperCreateDTO {
    private String name;
    private String description;

    private Integer totalScore;
    private Integer status;
}
