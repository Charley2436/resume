package com.zhangsan.resume.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.zhangsan.resume.entity.JobIntention;
import com.zhangsan.resume.service.JobIntentionService;
import com.zhangsan.resume.mapper.JobIntentionMapper;
import org.springframework.stereotype.Service;

/**
 * @author Charley
 * @description 针对表【job_intention(求职意向表)】的数据库操作Service实现
 * @createDate 2026-02-27 17:44:38
 */
@Service
public class JobIntentionServiceImpl extends ServiceImpl<JobIntentionMapper, JobIntention>
        implements JobIntentionService {
    /**
     * 根据简历ID获取求职意向
     *
     * @param resumeId 简历基础信息ID
     * @return JobIntention 求职意向
     */
    @Override
    public JobIntention getByResumeId(Long resumeId) {
        // 构造查询条件：根据resumeId查询
        LambdaQueryWrapper<JobIntention> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(JobIntention::getResumeId, resumeId);
        // 执行查询
        return this.baseMapper.selectOne(queryWrapper);
    }
}




