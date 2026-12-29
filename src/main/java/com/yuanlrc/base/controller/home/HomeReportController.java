package com.yuanlrc.base.controller.home;


import com.yuanlrc.base.bean.CodeMsg;
import com.yuanlrc.base.bean.Result;
import com.yuanlrc.base.entity.admin.People;
import com.yuanlrc.base.entity.admin.Report;
import com.yuanlrc.base.service.admin.ReportService;
import com.yuanlrc.base.util.SessionUtil;
import com.yuanlrc.base.util.ValidateEntityUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.ResponseBody;

@RequestMapping("/home/report")
@Controller
public class HomeReportController {

    @Autowired
    private ReportService reportService;

    @ResponseBody
    @RequestMapping(value = "/add",method = RequestMethod.POST)
    public Result<Boolean> add(Report report){
        //验证实体
        CodeMsg validate = ValidateEntityUtil.validate(report);
        if (validate.getCode() != CodeMsg.SUCCESS.getCode()){
            return Result.error(validate);
        }

        People homePeople = SessionUtil.getHomePeople();
        if (null == homePeople){
            return Result.error(CodeMsg.HOME_HOMEPEOPLE_NULL_ERROR_THREE);
        }

        //符合验证进行保存
        if (null == reportService.save(report)){
            return Result.error(CodeMsg.ADMIN_REPORT_ADD_ERROR);
        }
        return Result.success(true);
    }

}
