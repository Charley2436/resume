package com.zhangsan.resume.service;

import com.zhangsan.resume.entity.Education;
import com.baomidou.mybatisplus.extension.service.IService;

/**
 * @author Charley
 * @description 针对表【education(教育经历表)】的数据库操作Service
 * @createDate 2026-02-27 17:44:31
 */
public interface EducationService extends IService<Education> {
    /**
     * 根据简历ID获取教育背景
     *
     * @param resumeId 简历基础信息ID
     * @return Education 教育背景
     */
    Education getByResumeId(Long resumeId);
}
