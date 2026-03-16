package com.paper.dto;

import com.paper.common.BaseQuery;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
@EqualsAndHashCode(callSuper = true)
public class PaperQueryDTO extends BaseQuery {
    private Long subjectId;
    private Long chapterId;
    private Integer status;
    private String keyword;
    private String teacherName;
    private Long reviewerId;
}
