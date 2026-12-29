package com.yuanlrc.base.controller.admin;

import com.yuanlrc.base.bean.CodeMsg;
import com.yuanlrc.base.bean.PageBean;
import com.yuanlrc.base.bean.Result;
import com.yuanlrc.base.entity.admin.Vip;
import com.yuanlrc.base.service.admin.VipService;
import com.yuanlrc.base.util.ValidateEntityUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

@Controller
@RequestMapping("/admin/vip")
public class VipController {

    @Autowired
    private VipService vipService;

    /**
     * 根据name进行模糊查询全部
     * @param pageBean
     * @param vip
     * @param model
     * @return
     */
    @RequestMapping("/list")
    public String list(PageBean<Vip> pageBean, Vip vip, Model model){
        model.addAttribute("title","高级会员列表");
        model.addAttribute("name",vip.getName());
        model.addAttribute("pageBean",vipService.findAllByName(pageBean, vip));
        return "admin/vip/list";
    }

    /**
     * 进入保存页面
     * @return
     */
    @RequestMapping(value = "/add",method = RequestMethod.GET)
    public String add(){
        return "admin/vip/add";
    }

    /**
     * 进行表单验证并保存
     * @param vip
     * @return
     */
    @ResponseBody
    @RequestMapping(value = "/add",method = RequestMethod.POST)
    public Result<Boolean> add(Vip vip){
        //进行实体验证
        CodeMsg validate = ValidateEntityUtil.validate(vip);
        if(validate.getCode() != CodeMsg.SUCCESS.getCode()){
            return Result.error(validate);
        }

        Long count = vipService.count();
        if (count.intValue() >= 1){
            return Result.error(CodeMsg.ADMIN_VIP_ADD1_ERROR);
        }

        //实体验证符合进行保存
        if (null == vipService.save(vip)){
            return Result.error(CodeMsg.ADMIN_VIP_ADD_ERROR);
        }

        return Result.success(true);
    }

    /**
     * 进入编辑页面
     * @param model
     * @return
     */
    @RequestMapping(value = "/edit",method = RequestMethod.GET)
    public String edit(Model model,Long id){
        model.addAttribute("vip",vipService.find(id));
        return "admin/vip/edit";
    }

    /**
     * 表单提交验证,进行编辑
     * @param vip
     * @return
     */
    @RequestMapping(value = "/edit",method = RequestMethod.POST)
    @ResponseBody
    public Result<Boolean> edit(Vip vip){
        //进行实体校验
        CodeMsg validate = ValidateEntityUtil.validate(vip);
        if (validate.getCode() != CodeMsg.SUCCESS.getCode()){
            return Result.error(validate);
        }

        //符合实体校验,进行编辑
        if (null == vipService.save(vip)){
            return Result.error(CodeMsg.ADMIN_ACTIVITY_EDIT_ERROR);
        }
        return Result.success(true);
    }

    /**
     * 根据id删除
     * @param id
     * @return
     */
    @RequestMapping("/delete")
    @ResponseBody
    public Result<Boolean> delete(@RequestParam("id")Long id){
        try {
            vipService.deleteById(id);
        }catch (Exception e){
            return Result.error(CodeMsg.ADMIN_VIP_DELETE_ERROR);
        }
        return Result.success(true);
    }



}
