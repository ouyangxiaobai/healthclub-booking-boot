package com.yuanlrc.base.controller.admin;

import com.yuanlrc.base.bean.CodeMsg;
import com.yuanlrc.base.bean.PageBean;
import com.yuanlrc.base.bean.Result;
import com.yuanlrc.base.entity.admin.PayOrderLog;
import com.yuanlrc.base.entity.admin.People;
import com.yuanlrc.base.entity.admin.Staff;
import com.yuanlrc.base.service.admin.PayOrderLogService;
import com.yuanlrc.base.util.SessionUtil;
import com.yuanlrc.base.util.StringUtil;
import com.yuanlrc.base.util.ValidateEntityUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.ResponseBody;

import java.util.ArrayList;
import java.util.List;

@Controller
@RequestMapping("/admin/payOrderLog")
public class PayOrderLogController {

    @Autowired
    private PayOrderLogService payOrderLogService;

    /**
     * 进入列表页面
     * @return
     */
    @RequestMapping("/list")
    public String findAllByLikeName(PageBean<PayOrderLog> pageBean, PayOrderLog payOrderLog, Model model){
        model.addAttribute("title", "高级会员充值记录列表");
        if (null != payOrderLog.getPeople()){
            model.addAttribute("mobile",payOrderLog.getPeople().getMobile());
        }
        model.addAttribute("pageBean",payOrderLogService.findAllByPeopleMobile(pageBean,payOrderLog));
        return "admin/pay_order_log/list";
    }


    @RequestMapping(value = "/add",method = RequestMethod.POST)
    @ResponseBody
    public Result<String> add(PayOrderLog payOrderLog){
        People homePeople = SessionUtil.getHomePeople();
        payOrderLog.setOutTradeNo(StringUtil.getUniqueString("ylrcAlipay"));
        payOrderLog.setPeople(homePeople);
        //验证实体
        CodeMsg validate = ValidateEntityUtil.validate(payOrderLog);
        if (validate.getCode() != CodeMsg.SUCCESS.getCode()){
            return Result.error(validate);
        }

        //符合验证进行保存
        PayOrderLog savePayOrderLog = payOrderLogService.save(payOrderLog);
        if (null == savePayOrderLog){
            return Result.error(CodeMsg.PAYORDERLOG_ADD_ERROR);
        }

        return Result.success(savePayOrderLog.getOutTradeNo());
    }

}
