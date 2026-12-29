package com.yuanlrc.base.controller.admin;

import com.yuanlrc.base.bean.CodeMsg;
import com.yuanlrc.base.bean.PageBean;
import com.yuanlrc.base.bean.Result;
import com.yuanlrc.base.entity.admin.CoupleBack;
import com.yuanlrc.base.entity.admin.Role;
import com.yuanlrc.base.service.admin.CoupleBackService;
import com.yuanlrc.base.util.ValidateEntityUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.ResponseBody;


@Controller
@RequestMapping("/admin/coupleBack")
public class CoupleBackController {

    @Autowired
    private CoupleBackService coupleBackService;

    @RequestMapping("/list")
    public String list(Model model, PageBean<CoupleBack> pageBean) {
        model.addAttribute("pageBean", coupleBackService.findAllPage(pageBean));
        model.addAttribute("title", "留言列表");
        return "admin/couple_back/list";
    }

    @RequestMapping(value = "/edit", method = RequestMethod.GET)
    public String edit(Model model, Long id) {
        model.addAttribute("coupleBack", coupleBackService.find(id));
        return "admin/couple_back/edit";
    }

    /**
     * 回复修改表单提交处理
     *
     * @param coupleBack
     * @return
     */
    @RequestMapping(value = "/edit", method = RequestMethod.POST)
    @ResponseBody
    public Result<Boolean> edit(CoupleBack coupleBack) {
        //用统一验证实体方法验证是否合法
        if (coupleBack.getReply() == null || coupleBack.getReply().equals("")) {
            return Result.error(CodeMsg.ADMIN_COUPLEBACK_EDIT11_ERROR);
        }
        CoupleBack coupleBack1 = coupleBackService.find(coupleBack.getId());

        coupleBack1.setReply(coupleBack.getReply());

        if (coupleBackService.save(coupleBack1) == null) {
            return Result.error(CodeMsg.ADMIN_COUPLEBACK_EDIT_ERROR);
        }
        return Result.success(true);
    }

}
