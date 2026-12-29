package com.yuanlrc.base.controller.admin;

import com.yuanlrc.base.bean.CodeMsg;
import com.yuanlrc.base.bean.PageBean;
import com.yuanlrc.base.bean.Result;
import com.yuanlrc.base.entity.admin.Item;
import com.yuanlrc.base.entity.admin.Leave;
import com.yuanlrc.base.entity.admin.Staff;
import com.yuanlrc.base.entity.admin.User;
import com.yuanlrc.base.service.admin.LeaveService;
import com.yuanlrc.base.service.admin.StaffService;
import com.yuanlrc.base.util.SessionUtil;
import com.yuanlrc.base.util.ValidateEntityUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.ResponseBody;

@Controller
@RequestMapping("/admin/leave")
public class LeaveController {

    @Autowired
    private LeaveService leaveService;

    @Autowired
    private StaffService staffService;

    /**
     * 进入list页面
     * @param pageBean
     * @param model
     * @return
     */
    @RequestMapping("/list")
    public String list(PageBean<Leave> pageBean, Leave leave, Model model){
        model.addAttribute("pageBean",leaveService.findAllByName(pageBean,leave));
        model.addAttribute("title","请假列表");
        if (leave.getStaff()!=null){
            model.addAttribute("name",leave.getStaff().getName());
        }else {
            model.addAttribute("name","");
        }
        return "admin/leave/list";
    }

    /**
     * 进入list页面
     * @param pageBean
     * @param model
     * @return
     */
    @RequestMapping("/listPrivate")
    public String listPrivate(PageBean<Leave> pageBean, Model model){
        model.addAttribute("pageBean",leaveService.findAllSpecification(pageBean));
        model.addAttribute("title","请假列表");
        return "admin/leave/listPrivate";
    }



    /**
     * 进入保存页面
     * @return
     */
    @RequestMapping(value = "/add",method = RequestMethod.GET)
    public String add(){
        return "admin/leave/add";
    }

    /**
     * 进行表单验证并保存
     * @param leave
     * @return
     */
    @RequestMapping(value = "/add",method = RequestMethod.POST)
    @ResponseBody
    public Result<Boolean> add(Leave leave){
        User loginedUser = SessionUtil.getLoginedUser();
        Staff byUserId = staffService.findByUserId(loginedUser.getId());
        leave.setStaff(byUserId);
        //进行实体验证
        CodeMsg validate = ValidateEntityUtil.validate(leave);
        if (validate.getCode() != CodeMsg.SUCCESS.getCode()){
            return Result.error(validate);
        }

        //实体验证成功进行保存
        if (null == leaveService.save(leave)){
            return Result.error(CodeMsg.ADMIN_ITEM_ADD_ERROR);
        }

        return Result.success(true);
    }



}
