package com.zhangsan.resume.service;

import com.zhangsan.resume.entity.WorkExperience;
import com.baomidou.mybatisplus.extension.service.IService;

import java.util.List;

/**
* @author Charley
* @description 针对表【work_experience(工作经历表)】的数据库操作Service
* @createDate 2026-02-27 17:44:49
*/
public interface WorkExperienceService extends IService<WorkExperience> {

    /*
    * 根据简历id查询工作经历列表
    * @param resumeId 简历基础信息ID
    * @return List<WorkExperience> 工作经历列表*/
    List<WorkExperience> listByResumeId(Long resumeId);
}
