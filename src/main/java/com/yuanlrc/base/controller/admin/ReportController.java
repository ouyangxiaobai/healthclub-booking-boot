package com.yuanlrc.base.controller.admin;

import com.yuanlrc.base.bean.PageBean;
import com.yuanlrc.base.entity.admin.Report;
import com.yuanlrc.base.service.admin.ReportService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/admin/report")
public class ReportController {

    @Autowired
    private ReportService reportService;

    @RequestMapping("/list")
    public String list(Model model, PageBean<Report> pageBean){
        model.addAttribute("pageBean",reportService.findAllPage(pageBean));
        model.addAttribute("title","举报列表");
        return "admin/report/list";
    }

}
