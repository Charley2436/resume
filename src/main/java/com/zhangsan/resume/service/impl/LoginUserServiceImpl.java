package com.zhangsan.resume.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.zhangsan.resume.entity.LoginUser;
import com.zhangsan.resume.service.LoginUserService;
import com.zhangsan.resume.mapper.LoginUserMapper;
import org.springframework.stereotype.Service;

/**
* @author Charley
* @description 针对表【login_user(后台登录用户表)】的数据库操作Service实现
* @createDate 2026-02-27 17:44:44
*/
@Service
public class LoginUserServiceImpl extends ServiceImpl<LoginUserMapper, LoginUser>
    implements LoginUserService{

}




