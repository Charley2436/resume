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
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import javax.annotation.Resource;
import java.util.List;

/**
 * 后台简历修改控制器
 * @author 张三
 * @date 2026-02-20
 */
@Controller
@RequestMapping("/back")
public class BackResumeController {

    @Resource
    private ResumeBasicService resumeBasicService;

    @Resource
    private JobIntentionService jobIntentionService;

    @Resource
    private EducationService educationService;

    @Resource
    private CertificateService certificateService;

    @Resource
    private WorkExperienceService workExperienceService;

    /**
     * 后台登录页
     * @return String 登录页路径
     */
    @GetMapping("/login")
    public String loginPage() {
        return "back/login";
    }

    /**
     * 基础信息修改页
     * @param model 模型
     * @return String 基础信息修改页
     */
    @GetMapping("/basic-edit")
    public String basicEditPage(Model model) {
        ResumeBasic basic = resumeBasicService.getUniqueBasicInfo();
        model.addAttribute("basic", basic);
        return "back/basic-edit";
    }

    /**
     * 保存基础信息修改
     * @param basic 简历基础信息（前端表单自动绑定）
     * @return String 重定向到基础信息修改页
     */
    @PostMapping("/basic/save")
    public String saveBasic(ResumeBasic basic) {
        resumeBasicService.updateById(basic); // MyBatis-Plus自带更新方法
        return "redirect:/back/basic-edit";
    }

    /**
     * 求职意向修改页
     * @param model 模型
     * @return String 求职意向修改页
     */
    @GetMapping("/job-edit")
    public String jobEditPage(Model model) {
        ResumeBasic basic = resumeBasicService.getUniqueBasicInfo();
        JobIntention job = jobIntentionService.getByResumeId(basic.getId());
        model.addAttribute("job", job);
        return "back/job-edit";
    }

    /**
     * 保存求职意向修改
     * @param job 求职意向
     * @return String 重定向
     */
    @PostMapping("/job/save")
    public String saveJob(JobIntention job) {
        jobIntentionService.updateById(job);
        return "redirect:/back/job-edit";
    }

    /**
     * 教育背景修改页
     * @param model 模型
     * @return String 教育背景修改页
     */
    @GetMapping({"/education-edit","/edu-edit"})
    public String educationEdit(Model model) {
        ResumeBasic basic = resumeBasicService.getUniqueBasicInfo();
        // 空值容错：避免basic为空导致空指针
        if (basic == null) {
            basic = new ResumeBasic();
            basic.setId(1L); // 兜底默认ID
        }

        // 查询教育背景，空值容错
        Education edu = educationService.getByResumeId(basic.getId());
        if (edu == null) {
            edu = new Education();
            edu.setResumeId(basic.getId());
        }

        model.addAttribute("edu", edu);
        return "back/education-edit";
    }

    /**
     * 保存教育背景修改
     * @param education 教育背景
     * @return String 重定向
     */
    @PostMapping("/education/save")
    public String saveEducation(Education education) {
        educationService.updateById(education);
        return "redirect:/back/education-edit";
    }

    /**
     * 证书修改页
     * @param model 模型
     * @return String 证书修改页
     */
    /**
     * 证书编辑页面（匹配你访问的 /back/cert-edit 路径）
     */
    @GetMapping("/cert-edit")  // 关键1：路径改为 /back/cert-edit，和模板访问URL一致
    public String certEditPage(Model model) {
        // 1. 空值容错：如果基础信息为空，创建空对象避免空指针
        ResumeBasic basic = resumeBasicService.getUniqueBasicInfo();
        if (basic == null) {
            basic = new ResumeBasic();
            basic.setId(1L); // 给默认的简历ID，和你的业务场景匹配
        }

        // 2. 查询证书，空值容错
        Certificate cert = certificateService.getByResumeId(basic.getId());
        if (cert == null) {
            cert = new Certificate();
            cert.setResumeId(basic.getId()); // 绑定简历ID，避免模板中 resumeId 为空
        }

        // 3. 传入模板
        model.addAttribute("cert", cert);

        // 关键2：返回的模板名称改为 "back/cert-edit"（和你的模板文件名一致）
        return "back/cert-edit";
    }

    /**
     * 保存证书修改/新增（匹配模板里的 /back/cert/save 路径）
     */
    @PostMapping("/cert/save")  // 关键3：路径改为 /back/cert/save，和模板提交地址一致
    public String saveCert(Certificate cert) {
        certificateService.saveOrUpdate(cert); // MyBatis-Plus自带，自动判断新增/修改
        return "redirect:/back/cert-edit";
    }

    /**
     * 工作经历修改页
     * @param model 模型
     * @return String 工作经历修改页
     */
    @GetMapping("/work-edit")
    public String workEditPage(Model model) {
        ResumeBasic basic = resumeBasicService.getUniqueBasicInfo();
        List<WorkExperience> workList = workExperienceService.listByResumeId(basic.getId());
        model.addAttribute("workList", workList);
        return "back/work-edit";
    }

    /**
     * 保存工作经历修改
     * @param work 工作经历
     * @return String 重定向
     */
    @PostMapping("/work/save")
    public String saveWork(WorkExperience work) {
        workExperienceService.updateById(work);
        return "redirect:/back/work-edit";
    }

    /**
     * 删除工作经历
     * @param id 工作经历ID
     * @return String 重定向
     */
    @GetMapping("/work/delete")
    public String deleteWork(@RequestParam Long id) {
        workExperienceService.removeById(id);
        return "redirect:/back/work-edit";
    }
}