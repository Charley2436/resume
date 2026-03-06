package com.zhangsan.resume.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;

import java.time.LocalDateTime;
import java.util.Date;
import lombok.Data;

/**
 * 工作经历表
 * @TableName work_experience
 */
@TableName(value ="work_experience")
@Data
public class WorkExperience {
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
     * 公司名称
     */
    private String companyName;

    /**
     * 职位名称
     */
    private String position;

    /**
     * 入职时间
     */
    private String workStart;

    /**
     * 离职时间
     */
    private String workEnd;

    /**
     * 税前月薪
     */
    private String salaryRange;

    /**
     * 工作描述
     */
    private String workDesc;

    /**
     * 创建时间
     */
    private LocalDateTime createTime;

    /**
     * 更新时间
     */
    private LocalDateTime updateTime;
}