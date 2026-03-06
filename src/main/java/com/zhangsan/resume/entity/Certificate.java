package com.zhangsan.resume.entity;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import java.io.Serializable;
import java.time.LocalDateTime;

// 必须加@Data，lombok会自动生成getter/setter（包括getName()）
@Data
// 确保表名和数据库一致
@TableName("certificate")
public class Certificate implements Serializable {
    private static final long serialVersionUID = 1L;

    // 主键
    private Long id;
    // 简历ID（数据库字段resume_id）
    @TableField("resume_id")
    private Long resumeId;
    // 证书名称（数据库字段cert_name）
    @TableField("cert_name")
    private String certName;
    // 证书获取时间（数据库字段get_time）
    @TableField("get_time")
    private String getTime;
    // 创建时间
    private LocalDateTime createTime;
    // 更新时间
    private LocalDateTime updateTime;
}