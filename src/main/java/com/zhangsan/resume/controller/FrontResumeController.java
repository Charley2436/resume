package com.zhangsan.resume.controller;

import com.zhangsan.resume.entity.Certificate;
import com.zhangsan.resume.entity.Education;
import com.zhangsan.resume.entity.JobIntention;
import com.zhangsan.resume.entity.ResumeBasic;
import com.zhangsan.resume.entity.WorkExperience;
import com.zhangsan.resume.service.CertificateService;
import com.zhangsan.resume.service.EducationService;
import com.zhangsan.resume.service.JobIntentionService;
import com.zhangsan.resume.service.ResumeBasicService;
import com.zhangsan.resume.service.WorkExperienceService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import javax.annotation.Resource;
import java.util.List;

@Controller
@RequestMapping("/front")
public class FrontResumeController {
    /**
     * 注入简历基础信息服务（@Resource符合阿里规范，优先于@Autowired）
     */
    @Resource
    private ResumeBasicService resumeBasicService;

    /**
     * 注入求职意向服务
     */
    @Resource
    private JobIntentionService jobIntentionService;

    /**
     * 注入教育背景服务
     */
    @Resource
    private EducationService educationService;

    /**
     * 注入证书服务
     */
    @Resource
    private CertificateService certificateService;

    /**
     * 注入工作经历服务
     */
    @Resource
    private WorkExperienceService workExperienceService;

    /**
     * 简历展示页
     * @param model 模型，用于向前端传递数据
     * @return String 前端页面路径
     */
    @GetMapping("/resume")
    public String showResume(Model model) {
        // 1. 获取简历基础信息
        ResumeBasic basicInfo = resumeBasicService.getUniqueBasicInfo();
        Long resumeId = basicInfo.getId();

        // 2. 获取求职意向
        JobIntention jobIntention = jobIntentionService.getByResumeId(resumeId);

        // 3. 获取教育背景
        Education education = educationService.getByResumeId(resumeId);

        // 4. 获取证书
        Certificate certificate = certificateService.getByResumeId(resumeId);

        // 5. 获取工作经历列表
        List<WorkExperience> workList = workExperienceService.listByResumeId(resumeId);

        // 6. 将数据放入模型，传递给前端
        model.addAttribute("basic", basicInfo);
        model.addAttribute("job", jobIntention);
        model.addAttribute("education", education);
        model.addAttribute("cert", certificate);
        model.addAttribute("workList", workList);

        // 返回前台简历页
        return "front/resume";
    }
}
