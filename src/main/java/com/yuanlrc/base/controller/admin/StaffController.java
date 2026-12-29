package com.yuanlrc.base.controller.admin;

import com.yuanlrc.base.annotion.ValidateEntity;
import com.yuanlrc.base.bean.CodeMsg;
import com.yuanlrc.base.bean.PageBean;
import com.yuanlrc.base.bean.Result;
import com.yuanlrc.base.entity.admin.Role;
import com.yuanlrc.base.entity.admin.Staff;
import com.yuanlrc.base.entity.admin.User;
import com.yuanlrc.base.service.admin.OperaterLogService;
import com.yuanlrc.base.service.admin.RoleService;
import com.yuanlrc.base.service.admin.StaffService;
import com.yuanlrc.base.service.admin.UserService;
import com.yuanlrc.base.util.StringUtil;
import com.yuanlrc.base.util.ValidateEntityUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.ResponseBody;

@Controller
@RequestMapping("/admin/staff")
public class StaffController {

    @Autowired
    private StaffService staffService;

    @Autowired
    private UserService userService;

    @Autowired
    private RoleService roleService;

    @Autowired
    private OperaterLogService operaterLogService;

    /**
     * 进入列表页面
     * @return
     */
    @RequestMapping("/list")
    public String findAllByLikeName(PageBean<Staff> pageBean,Staff staff,Model model){
        model.addAttribute("title", "职工列表");
        model.addAttribute("name",staff.getName());
        model.addAttribute("pageBean",staffService.findAllByLikeName(pageBean,staff));
        return "admin/staff/list";
    }

    /**
     * 进入保存页面
     * @return
     */
    @RequestMapping(value = "/add", method = RequestMethod.GET)
    public String add(){
        return "admin/staff/add";
    }

    /**
     * 提交表单校验并保存
     * @param staff
     * @return
     */
    @ResponseBody
    @RequestMapping(value = "/add", method = RequestMethod.POST)
    public Result<Boolean> add(Staff staff, User user) {
        staff.setWorkNumber(StringUtil.getUniqueString("y"));
        //进行实体校验
        CodeMsg validate = ValidateEntityUtil.validate(staff);
        if (validate.getCode() != CodeMsg.SUCCESS.getCode()){
            return Result.error(validate);
        }
        user.setUsername(user.getMobile());
        CodeMsg validate1 = ValidateEntityUtil.validate(user);
        if (validate1.getCode() != CodeMsg.SUCCESS.getCode()){
            return Result.error(validate1);
        }
        //校验职工手机号是否唯一
        if (userService.isExistUsername(user.getMobile(),0L)){
            return Result.error(CodeMsg.ADMIN_MOBILE_EXIST);
        }
        //判断是否有该角色
        Role firstByTypeRole = roleService.findFirstByType(staff.getType());
        if (firstByTypeRole == null){
            return Result.error(CodeMsg.ADMIN_STAFF_ROLE_ERROR);
        }
        //符合验证,进行保存
        if (staffService.saveStaff(staff,user,firstByTypeRole) == 1) {
            return Result.error(CodeMsg.ADMIN_STAFF_ADD_ERROR);
        }
        //保存完成进行日志记录
        operaterLogService.add("添加职工，职工号：" + staff.getWorkNumber());

        return Result.success(true);
    }

    /**
     * 进入编辑页面
     * @return
     */
    @RequestMapping(value = "/edit",method = RequestMethod.GET)
    public String edit(Long id, Model model){
        model.addAttribute("staff",staffService.find(id));
        return "admin/staff/edit";
    }

    /**
     * 提交表单校验并编辑
     * @param staff
     * @return
     */
    @ResponseBody
    @RequestMapping(value = "/edit", method = RequestMethod.POST)
    public Result<Boolean> edit(Staff staff,User user) {
        //进行实体校验
        CodeMsg validate = ValidateEntityUtil.validate(staff);
        if (validate.getCode() != CodeMsg.SUCCESS.getCode()){
            return Result.error(validate);
        }
        user.setUsername(user.getMobile());
        CodeMsg validate1 = ValidateEntityUtil.validate(user);
        if (validate1.getCode() != CodeMsg.SUCCESS.getCode()){
            return Result.error(validate1);
        }

        //校验职工手机号是否唯一
        if (userService.isExistUsername(user.getMobile(),staff.getUser().getId())){
            return Result.error(CodeMsg.ADMIN_MOBILE_EXIST);
        }

        //判断是否有该角色
        Role firstByTypeRole = roleService.findFirstByType(staff.getType());
        if (firstByTypeRole == null){
            return Result.error(CodeMsg.ADMIN_STAFF_ROLE_ERROR);
        }

        //符合验证,进行保存
        if (staffService.saveStaff(staff,user,firstByTypeRole) == 1) {
            return Result.error(CodeMsg.ADMIN_STAFF_EDIT_ERROR);
        }
        //保存完成进行日志记录
        operaterLogService.add("编辑职工，职工号：" + staff.getWorkNumber());

        return Result.success(true);
    }

    @ResponseBody
    @RequestMapping(value = "delete",method = RequestMethod.POST)
    public Result<Boolean> delete(Long id){
        try {
            staffService.deleteById(id);
        }catch (Exception e){
            return Result.error(CodeMsg.ADMIN_STAFF_DELETE_ERROR);
        }
        operaterLogService.add("删除职工，职工id：" + id);
        return Result.success(true);
    }


}
