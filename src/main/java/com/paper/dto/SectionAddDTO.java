package com.paper.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @author yangxuejiao
 * @description 新增大题前端请求参数
 * @createDate 2026/2/22 21:32
 */
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class SectionAddDTO {
    private Long paperId;
    private String title;
    private String remark; //大题备注
}
