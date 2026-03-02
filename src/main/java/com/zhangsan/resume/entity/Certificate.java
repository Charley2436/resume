package com.zhangsan.resume.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;

import java.time.LocalDateTime;
import java.util.Date;
import lombok.Data;

/**
 * 证书表
 * @TableName certificate
 */
@TableName(value ="certificate")
@Data
public class Certificate {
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
     * 证书名称
     */
    private String certName;

    /**
     * 获得时间
     */
    private String getName;

    /**
     * 创建时间
     */
    private LocalDateTime createTime;

    /**
     * 更新时间
     */
    private LocalDateTime updateTime;
}