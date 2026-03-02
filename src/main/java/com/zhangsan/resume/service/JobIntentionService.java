package com.zhangsan.resume.service;

import com.zhangsan.resume.entity.JobIntention;
import com.baomidou.mybatisplus.extension.service.IService;

/**
 * @author Charley
 * @description 针对表【job_intention(求职意向表)】的数据库操作Service
 * @createDate 2026-02-27 17:44:38
 */
public interface JobIntentionService extends IService<JobIntention> {
    /**
     * 根据简历ID获取求职意向
     *
     * @param resumeId 简历基础信息ID
     * @return JobIntention 求职意向
     */
    JobIntention getByResumeId(Long resumeId);
}
