package com.zhangsan.resume.service;

import com.zhangsan.resume.entity.ResumeBasic;
import com.baomidou.mybatisplus.extension.service.IService;

/**
* @author Charley
* @description 针对表【resume_basic(简历基础信息表)】的数据库操作Service
* @createDate 2026-02-27 17:44:46
*/
public interface ResumeBasicService extends IService<ResumeBasic> {
    /*
    * 获取唯一的简历基础信息
    * @return ResumeBasic 简历基础信息
    * */
    ResumeBasic getUniqueBasicInfo();
}
