package com.paper.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class PaperUpdateDTO {
    private Long id;
    private String name;
    private String description;
    private Integer totalScore;
    private Integer status;
}
