package com.zhangsan.resume.mapper;

import com.zhangsan.resume.entity.Certificate;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;

/**
* @author Charley
* @description 针对表【certificate(证书表)】的数据库操作Mapper
* @createDate 2026-02-27 17:44:21
* @Entity com.zhangsan.resume.entity.Certificate
*/
@Mapper
public interface CertificateMapper extends BaseMapper<Certificate> {

}




