package com.zhangsan.resume.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.zhangsan.resume.entity.ResumeBasic;
import com.zhangsan.resume.service.ResumeBasicService;
import com.zhangsan.resume.mapper.ResumeBasicMapper;
import org.springframework.stereotype.Service;

/**
* @author Charley
* @description 针对表【resume_basic(简历基础信息表)】的数据库操作Service实现
* @createDate 2026-02-27 17:44:46
*/
@Service
public class ResumeBasicServiceImpl extends ServiceImpl<ResumeBasicMapper, ResumeBasic>
    implements ResumeBasicService{
    /*
     * 获取唯一的简历基础信息
     * @return ResumeBasic 简历基础信息
     * */
    @Override
    public ResumeBasic getUniqueBasicInfo() {
        // 构造查询条件：查询第一条数据（LambdaQueryWrapper符合阿里规范，避免字符串硬编码）
        LambdaQueryWrapper<ResumeBasic> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.last("LIMIT 1");
        // 执行查询
        return this.baseMapper.selectOne(queryWrapper);
    }

}




