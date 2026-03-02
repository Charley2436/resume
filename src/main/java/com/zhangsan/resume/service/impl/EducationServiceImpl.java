package com.zhangsan.resume.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.zhangsan.resume.entity.Education;
import com.zhangsan.resume.service.EducationService;
import com.zhangsan.resume.mapper.EducationMapper;
import org.springframework.stereotype.Service;

/**
 * @author Charley
 * @description 针对表【education(教育经历表)】的数据库操作Service实现
 * @createDate 2026-02-27 17:44:31
 */
@Service
public class EducationServiceImpl extends ServiceImpl<EducationMapper, Education> implements EducationService {
    /**
     * 根据简历ID获取教育背景
     *
     * @param resumeId 简历基础信息ID
     * @return Education 教育背景
     */
    @Override
    public Education getByResumeId(Long resumeId) {
        LambdaQueryWrapper<Education> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(Education::getResumeId, resumeId);
        return this.baseMapper.selectOne(queryWrapper);
    }
}




