package com.yuanlrc.base.controller.admin;


import com.yuanlrc.base.bean.CodeMsg;
import com.yuanlrc.base.bean.PageBean;
import com.yuanlrc.base.bean.Result;
import com.yuanlrc.base.entity.admin.Activity;
import com.yuanlrc.base.service.admin.ActivityService;
import com.yuanlrc.base.util.ValidateEntityUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

@Controller
@RequestMapping("/admin/activity")
public class ActivityController {

    @Autowired
    private ActivityService activityService;

    @RequestMapping("/list")
    public String list(PageBean<Activity> pageBean, Model model){
        model.addAttribute("pageBean",activityService.findAllPage(pageBean));
        model.addAttribute("title","活动列表,请确保活动图宽为1920px,高为700px,活动内容编辑在图片上做为前台的banner图");
        return "admin/activity/list";
    }

    @RequestMapping(value = "/add",method = RequestMethod.GET)
    public String add(){
        return "admin/activity/add";
    }

    @RequestMapping(value = "/add",method = RequestMethod.POST)
    @ResponseBody
    public Result<Boolean> add(Activity activity){
        //验证实体
        CodeMsg validate = ValidateEntityUtil.validate(activity);
        if (validate.getCode() != CodeMsg.SUCCESS.getCode()){
            return Result.error(validate);
        }

        //符合验证实体
        if (null == activityService.save(activity)){
            return Result.error(CodeMsg.ADMIN_ACTIVITY_ADD_ERROR);
        }
        return Result.success(true);
    }

    @RequestMapping(value = "/edit",method = RequestMethod.GET)
    public String edit(Model model, @RequestParam("id")Long id){
        model.addAttribute("activity",activityService.find(id));
        return "admin/activity/edit";
    }

    @RequestMapping(value = "/edit",method = RequestMethod.POST)
    @ResponseBody
    public Result<Boolean> edit(Activity activity){
        //验证实体
        CodeMsg validate = ValidateEntityUtil.validate(activity);
        if (validate.getCode() != CodeMsg.SUCCESS.getCode()){
            return Result.error(validate);
        }

        //符合验证实体
        if (null == activityService.save(activity)){
            return Result.error(CodeMsg.ADMIN_ACTIVITY_ADD_ERROR);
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
            activityService.deleteById(id);
        }catch (Exception e){
            return Result.error(CodeMsg.ADMIN_ACTIVITY_DELETE_ERROR);
        }
        return Result.success(true);
    }


}
