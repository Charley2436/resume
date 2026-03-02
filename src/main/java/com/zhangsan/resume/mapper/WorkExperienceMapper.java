package com.zhangsan.resume.mapper;

import com.zhangsan.resume.entity.WorkExperience;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;

/**
* @author Charley
* @description 针对表【work_experience(工作经历表)】的数据库操作Mapper
* @createDate 2026-02-27 17:44:49
* @Entity com.zhangsan.resume.entity.WorkExperience
*/
@Mapper
public interface WorkExperienceMapper extends BaseMapper<WorkExperience> {

}




