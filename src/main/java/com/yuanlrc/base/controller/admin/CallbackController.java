package com.yuanlrc.base.controller.admin;

import com.yuanlrc.base.annotion.ValidateEntity;
import com.yuanlrc.base.bean.CodeMsg;
import com.yuanlrc.base.bean.PageBean;
import com.yuanlrc.base.bean.Result;
import com.yuanlrc.base.entity.admin.Callback;
import com.yuanlrc.base.entity.admin.CoupleBack;
import com.yuanlrc.base.entity.admin.People;
import com.yuanlrc.base.service.admin.CallbackService;
import com.yuanlrc.base.service.admin.PeopleService;
import com.yuanlrc.base.util.ValidateEntityUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.ResponseBody;

import java.util.List;

@Controller
@RequestMapping("/admin/callback")
public class CallbackController {

    @Autowired
    private CallbackService callbackService;

    @Autowired
    private PeopleService peopleService;

    /**
     * 进入list页面
     * @return
     */
    @RequestMapping(value = "/list", method = RequestMethod.GET)
    public String list(Model model, PageBean<People> pageBean){
        PageBean<People> allByTime = peopleService.findAllByTime(pageBean);
        List<People> content = allByTime.getContent();
        content.forEach(people -> {
            Callback byPeopleId = callbackService.findByPeopleId(people.getId());
            if (byPeopleId != null){
                people.setCallbackText(byPeopleId.getCountent());
            }
        });
        model.addAttribute("pageBean",allByTime);
        model.addAttribute("title","会员回访列表");
        return "admin/callback/list";
    }

    @RequestMapping(value = "/add", method = RequestMethod.GET)
    public String add(Long id,Model model) {
        model.addAttribute("peopleId",id);
        return "admin/callback/edit";
    }

    /**
     * 回复修改表单提交处理
     *
     * @param callback
     * @return
     */
    @RequestMapping(value = "/add", method = RequestMethod.POST)
    @ResponseBody
    public Result<Boolean> add(Callback callback) {
        //用统一验证实体方法验证是否合法
        CodeMsg validate = ValidateEntityUtil.validate(callback);
        if (validate.getCode() != CodeMsg.SUCCESS.getCode()){
            return  Result.error(validate);
        }

        if (callbackService.save(callback) == null) {
            return Result.error(CodeMsg.ADMIN_COUPLEBACK_EDIT_ERROR);
        }
        return Result.success(true);
    }

}

