package com.zhangsan.resume.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.zhangsan.resume.entity.Certificate;
import com.zhangsan.resume.service.CertificateService;
import com.zhangsan.resume.mapper.CertificateMapper;
import org.springframework.stereotype.Service;

/**
 * @author Charley
 * @description 针对表【certificate(证书表)】的数据库操作Service实现
 * @createDate 2026-02-27 17:44:21
 */
@Service
public class CertificateServiceImpl extends ServiceImpl<CertificateMapper, Certificate>
        implements CertificateService {
    /**
     * 根据简历ID获取证书
     *
     * @param resumeId 简历基础信息ID
     * @return Certificate 证书
     */
    @Override
    public Certificate getByResumeId(Long resumeId) {
        LambdaQueryWrapper<Certificate> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(Certificate::getResumeId, resumeId);
        return this.baseMapper.selectOne(queryWrapper);
    }
}




