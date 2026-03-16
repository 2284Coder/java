package com.paper.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.paper.common.UserHolder;
import com.paper.dto.CollaboratorAddDTO;
import com.paper.entity.Paper;
import com.paper.entity.PaperCollaborator;
import com.paper.entity.SysUser;
import com.paper.mapper.PaperCollaboratorMapper;
import com.paper.mapper.SysUserMapper;
import com.paper.service.PaperCollaboratorService;
import com.paper.service.PaperService;
import com.paper.vo.PaperCollaboratorVO;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Collections;
import java.util.Map;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class PaperCollaboratorServiceImpl implements PaperCollaboratorService {

    private final PaperCollaboratorMapper paperCollaboratorMapper;
    private final PaperService paperService;
    private final SysUserMapper sysUserMapper;

    @Override
    public void add(CollaboratorAddDTO dto) {
        if (dto == null || dto.getPaperId() == null || dto.getUserId() == null) {
            throw new IllegalArgumentException("参数错误");
        }
        if (dto.getPermission() == null) {
            dto.setPermission(1);
        }

        SysUser current = UserHolder.get();
        if (current == null) {
            throw new IllegalStateException("未登录");
        }
        if (!canManagePaper(dto.getPaperId(), current.getId())) {
            throw new IllegalStateException("无权限");
        }

        PaperCollaborator existing = paperCollaboratorMapper.selectOne(new LambdaQueryWrapper<PaperCollaborator>()
                .eq(PaperCollaborator::getPaperId, dto.getPaperId())
                .eq(PaperCollaborator::getUserId, dto.getUserId())
                .last("limit 1"));

        if (existing == null) {
            PaperCollaborator pc = new PaperCollaborator();
            pc.setPaperId(dto.getPaperId());
            pc.setUserId(dto.getUserId());
            pc.setPermission(dto.getPermission());
            pc.setCreatedAt(LocalDateTime.now());
            pc.setUpdatedAt(LocalDateTime.now());
            paperCollaboratorMapper.insert(pc);
        } else {
            existing.setPermission(dto.getPermission());
            existing.setUpdatedAt(LocalDateTime.now());
            paperCollaboratorMapper.updateById(existing);
        }
    }

    @Override
    public void remove(Long id) {
        if (id == null) {
            return;
        }
        SysUser current = UserHolder.get();
        if (current == null) {
            throw new IllegalStateException("未登录");
        }

        PaperCollaborator pc = paperCollaboratorMapper.selectById(id);
        if (pc == null) {
            return;
        }

        if (!canManagePaper(pc.getPaperId(), current.getId())) {
            throw new IllegalStateException("无权限");
        }

        paperCollaboratorMapper.deleteById(id);
    }

    @Override
    public List<PaperCollaboratorVO> listByPaperId(Long paperId) {
        List<PaperCollaborator> list = paperCollaboratorMapper.selectList(new LambdaQueryWrapper<PaperCollaborator>()
                .eq(PaperCollaborator::getPaperId, paperId)
                .orderByDesc(PaperCollaborator::getId));
        if (list == null || list.isEmpty()) {
            return Collections.emptyList();
        }

        Set<Long> userIds = list.stream().map(PaperCollaborator::getUserId).filter(id -> id != null).collect(Collectors.toSet());
        Map<Long, SysUser> userMap = sysUserMapper.selectBatchIds(userIds).stream()
                .collect(Collectors.toMap(SysUser::getId, u -> u, (a, b) -> a));

        return list.stream().map(pc -> {
            PaperCollaboratorVO vo = new PaperCollaboratorVO();
            vo.setId(pc.getId());
            vo.setPaperId(pc.getPaperId());
            vo.setUserId(pc.getUserId());
            vo.setPermission(pc.getPermission());
            vo.setUpdatedAt(pc.getUpdatedAt());
            SysUser u = userMap.get(pc.getUserId());
            if (u != null) {
                vo.setUsername(u.getUsername());
                vo.setNickname(u.getNickname());
            }
            return vo;
        }).collect(Collectors.toList());
    }

    @Override
    public boolean canEditPaper(Long paperId, Long userId) {
        if (paperId == null || userId == null) {
            return false;
        }
        Paper paper = paperService.getById(paperId);
        if (paper == null) {
            return false;
        }
        if (paper.getCreatorId() != null && paper.getCreatorId().equals(userId)) {
            return true;
        }

        PaperCollaborator pc = paperCollaboratorMapper.selectOne(new LambdaQueryWrapper<PaperCollaborator>()
                .eq(PaperCollaborator::getPaperId, paperId)
                .eq(PaperCollaborator::getUserId, userId)
                .last("limit 1"));

        return pc != null && pc.getPermission() != null && pc.getPermission() == 1;
    }

    @Override
    public boolean canManagePaper(Long paperId, Long userId) {
        if (paperId == null || userId == null) {
            return false;
        }
        Paper paper = paperService.getById(paperId);
        if (paper == null) {
            return false;
        }
        return paper.getCreatorId() != null && paper.getCreatorId().equals(userId);
    }
}
