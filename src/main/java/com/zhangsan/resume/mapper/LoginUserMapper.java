package com.zhangsan.resume.mapper;

import com.zhangsan.resume.entity.LoginUser;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;

/**
* @author Charley
* @description 针对表【login_user(后台登录用户表)】的数据库操作Mapper
* @createDate 2026-02-27 17:44:44
* @Entity com.zhangsan.resume.entity.LoginUser
*/
@Mapper
public interface LoginUserMapper extends BaseMapper<LoginUser> {

}




