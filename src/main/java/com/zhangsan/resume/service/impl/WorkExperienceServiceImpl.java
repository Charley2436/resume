package com.zhangsan.resume.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.zhangsan.resume.entity.WorkExperience;
import com.zhangsan.resume.service.WorkExperienceService;
import com.zhangsan.resume.mapper.WorkExperienceMapper;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * @author Charley
 * @description 针对表【work_experience(工作经历表)】的数据库操作Service实现
 * @createDate 2026-02-27 17:44:49
 */
@Service
public class WorkExperienceServiceImpl extends ServiceImpl<WorkExperienceMapper, WorkExperience>
        implements WorkExperienceService {
    /*
     * 根据简历id查询工作经历列表
     * @param resumeId 简历基础信息ID
     * @return List<WorkExperience> 工作经历列表*/
    @Override
    public List<WorkExperience> listByResumeId(Long resumeId) {
        LambdaQueryWrapper<WorkExperience> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(WorkExperience::getResumeId, resumeId);
        queryWrapper.orderByDesc(WorkExperience::getWorkStart);
        return this.baseMapper.selectList(queryWrapper);
    }

}




