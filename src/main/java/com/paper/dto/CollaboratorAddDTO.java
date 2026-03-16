package com.paper.dto;

import lombok.Data;

@Data
public class CollaboratorAddDTO {
    private Long paperId;
    private Long userId;
    /**
     * 1=可编辑 2=只读
     */
    private Integer permission;
}
