package com.zhangsan.resume.mapper;

import com.zhangsan.resume.entity.ResumeBasic;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;

/**
* @author Charley
* @description 针对表【resume_basic(简历基础信息表)】的数据库操作Mapper
* @createDate 2026-02-27 17:44:46
* @Entity com.zhangsan.resume.entity.ResumeBasic
*/
@Mapper
public interface ResumeBasicMapper extends BaseMapper<ResumeBasic> {

}




