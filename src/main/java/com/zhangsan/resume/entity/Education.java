package com.zhangsan.resume.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;

import java.time.LocalDateTime;
import java.util.Date;
import lombok.Data;

/**
 * 教育经历表
 * @TableName education
 */
@TableName(value ="education")
@Data
public class Education {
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
     * 学校名称
     */
    private String schoolName;

    /**
     * 就读开始时间
     */
    private String startTime;

    /**
     * 就读结束时间
     */
    private String endTime;

    /**
     * 所学专业
     */
    private String major;

    /**
     * 学历
     */
    private String degree;

    /**
     * 创建时间
     */
    private LocalDateTime createTime;

    /**
     * 更新时间
     */
    private LocalDateTime updateTime;
}