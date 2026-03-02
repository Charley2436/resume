package com.zhangsan.resume.mapper;

import com.zhangsan.resume.entity.JobIntention;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;

/**
* @author Charley
* @description 针对表【job_intention(求职意向表)】的数据库操作Mapper
* @createDate 2026-02-27 17:44:38
* @Entity com.zhangsan.resume.entity.JobIntention
*/
@Mapper
public interface JobIntentionMapper extends BaseMapper<JobIntention> {

}




