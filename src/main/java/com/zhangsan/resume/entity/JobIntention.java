package com.zhangsan.resume.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;

import java.time.LocalDateTime;
import java.util.Date;
import lombok.Data;

/**
 * 求职意向表
 * @TableName job_intention
 */
@TableName(value ="job_intention")
@Data
public class JobIntention {
    /**
     * 主键ID
     */
    @TableId(type = IdType.AUTO)
    private Long id;

    /**
     * 关联简历基础信息ID
     */
    private Long resumeId;

    /**
     * 从事职位
     */
    private String jobPosition;

    /**
     * 期望月薪
     */
    private String expectedSalary;

    /**
     * 创建时间
     */
    private LocalDateTime createTime;

    /**
     * 更新时间
     */
    private LocalDateTime updateTime;
}