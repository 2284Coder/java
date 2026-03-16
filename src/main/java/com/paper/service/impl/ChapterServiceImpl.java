package com.paper.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.paper.entity.Chapter;
import com.paper.mapper.ChapterMapper;
import com.paper.service.ChapterService;
import org.springframework.stereotype.Service;

/**
 * @author yangxuejiao
 * @description
 * @createDate 2026/2/1 19:41
 */
@Service
public class ChapterServiceImpl extends ServiceImpl<ChapterMapper, Chapter> implements ChapterService {
}