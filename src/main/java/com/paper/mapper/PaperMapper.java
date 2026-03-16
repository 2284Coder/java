package com.paper.mapper;
import com.baomidou.mybatisplus.core.conditions.Wrapper;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.paper.dto.PaperQueryDTO;
import com.paper.entity.Paper;
import com.paper.vo.PaperListVO;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.session.ResultHandler;

import java.io.Serializable;
import java.util.Collection;
import java.util.List;
import java.util.Map;

/**
* @author yangxuejiao
* @description 针对表【paper(试卷主表，存储试卷基础信息)】的数据库操作Mapper
* @createDate 2026-02-22 20:12:13
* @Entity paper.domain.Paper
*/
@Mapper
public interface PaperMapper extends BaseMapper<Paper> {

    int deleteByPrimaryKey(Long id);

    int insert(Paper record);

    int insertSelective(Paper record);

    Paper selectByPrimaryKey(Long id);

    int updateByPrimaryKeySelective(Paper record);

    int updateByPrimaryKey(Paper record);

    List<PaperListVO> selectPaperList(@Param("dto") PaperQueryDTO dto);

    Integer countPaperList(@Param("dto") PaperQueryDTO dto);

    PaperListVO selectPaperDetail(@Param("id") Long id);

}
