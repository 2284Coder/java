package com.paper.vo;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class PaperCollaboratorVO {
    private Long id;
    private Long paperId;
    private Long userId;
    private String username;
    private String nickname;
    private Integer permission;
    private LocalDateTime updatedAt;
}
