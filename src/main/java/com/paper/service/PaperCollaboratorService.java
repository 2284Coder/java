package com.paper.service;

import com.paper.dto.CollaboratorAddDTO;
import com.paper.vo.PaperCollaboratorVO;

import java.util.List;

public interface PaperCollaboratorService {

    void add(CollaboratorAddDTO dto);

    void remove(Long id);

    List<PaperCollaboratorVO> listByPaperId(Long paperId);

    boolean canEditPaper(Long paperId, Long userId);

    boolean canManagePaper(Long paperId, Long userId);
}
