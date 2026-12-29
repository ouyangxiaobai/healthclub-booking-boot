package com.yuanlrc.base.controller.admin;

import com.yuanlrc.base.bean.CodeMsg;
import com.yuanlrc.base.bean.PageBean;
import com.yuanlrc.base.bean.Result;
import com.yuanlrc.base.entity.admin.GymInfo;
import com.yuanlrc.base.service.admin.GymInfoService;
import com.yuanlrc.base.util.ValidateEntityUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import java.util.List;

@Controller
@RequestMapping("/admin/gymInfo")
public class GymInfoController {

    @Autowired
    private GymInfoService gymInfoService;

    @RequestMapping("/list")
    public String list(Model model, PageBean<GymInfo> pageBean) {
        List<GymInfo> all = gymInfoService.findAll();
        pageBean.setContent(all);
        pageBean.setTotal(all.size());
        pageBean.setTotalPage(all.size());
        model.addAttribute("pageBean", pageBean);
        model.addAttribute("title", "健身房信息列表");
        return "admin/gym_info/list";
    }

    /**
     * 进入保存页面
     *
     * @return
     */
    @RequestMapping(value = "/add", method = RequestMethod.GET)
    public String add() {
        return "admin/gym_info/add";
    }

    /**
     * 表单验证并保存
     *
     * @param gymInfo
     * @return
     */
    @ResponseBody
    @RequestMapping(value = "/add", method = RequestMethod.POST)
    public Result<Boolean> add(GymInfo gymInfo) {
        //进行实体验证
        CodeMsg validate = ValidateEntityUtil.validate(gymInfo);
        if (validate.getCode() != CodeMsg.SUCCESS.getCode()) {
            return Result.error(validate);
        }

        Long count = gymInfoService.count();
        if (count >= 1) {
            return Result.error(CodeMsg.ADMIN_GYMINFO_ADD1_ERROR);
        }

        if (null == gymInfoService.save(gymInfo)) {
            return Result.error(CodeMsg.ADMIN_GYMINFO_ADD_ERROR);
        }
        return Result.success(true);
    }

    /**
     * 进入编辑页面
     *
     * @return
     */
    @RequestMapping(value = "/edit", method = RequestMethod.GET)
    public String edit(Model model, Long id) {
        model.addAttribute("gymInfo", gymInfoService.find(id));
        return "admin/gym_info/edit";
    }

    /**
     * 表单验证并编辑
     *
     * @param gymInfo
     * @return
     */
    @ResponseBody
    @RequestMapping(value = "/edit", method = RequestMethod.POST)
    public Result<Boolean> edit(GymInfo gymInfo) {
        //进行实体验证
        CodeMsg validate = ValidateEntityUtil.validate(gymInfo);
        if (validate.getCode() != CodeMsg.SUCCESS.getCode()) {
            return Result.error(validate);
        }

        if (null == gymInfoService.save(gymInfo)) {
            return Result.error(CodeMsg.ADMIN_GYMINFO_EDIT_ERROR);
        }
        return Result.success(true);
    }

    /**
     * 根据id删除
     *
     * @param id
     * @return
     */
    @ResponseBody
    @RequestMapping(value = "/delete", method = RequestMethod.POST)
    public Result<Boolean> deleteById(@RequestParam("id") Long id) {
        try {
            gymInfoService.deleteById(id);
        } catch (Exception e) {
            return Result.error(CodeMsg.ADMIN_GYMINFO_DELETE_ERROR);
        }
        return Result.success(true);
    }


}
