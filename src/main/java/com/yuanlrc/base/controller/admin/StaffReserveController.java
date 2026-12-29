package com.yuanlrc.base.controller.admin;

import com.yuanlrc.base.bean.PageBean;
import com.yuanlrc.base.entity.admin.CoupleBack;
import com.yuanlrc.base.entity.admin.StaffReserve;
import com.yuanlrc.base.service.admin.StaffReserveService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/admin/staffReserve")
public class StaffReserveController {

    @Autowired
    private StaffReserveService staffReserveService;

    @RequestMapping("/list")
    public String list(Model model, PageBean<StaffReserve> pageBean,StaffReserve staffReserve){
        model.addAttribute("pageBean",staffReserveService.findAllByLikeStaffName(pageBean,staffReserve));
        if (staffReserve.getPeople() != null){
            model.addAttribute("mobile",staffReserve.getPeople().getMobile());
        }
        model.addAttribute("title","教练预约列表");
        return "admin/staff_reserve/list";
    }

}
