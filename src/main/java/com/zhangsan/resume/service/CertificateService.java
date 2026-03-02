package com.zhangsan.resume.service;

import com.zhangsan.resume.entity.Certificate;
import com.baomidou.mybatisplus.extension.service.IService;

/**
* @author Charley
* @description 针对表【certificate(证书表)】的数据库操作Service
* @createDate 2026-02-27 17:44:21
*/
public interface CertificateService extends IService<Certificate> {
    /**
     * 根据简历ID获取证书
     * @param resumeId 简历基础信息ID
     * @return Certificate 证书
     */
    Certificate getByResumeId(Long resumeId);
}
