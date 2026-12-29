package com.yuanlrc.base.controller.home;

import com.yuanlrc.base.bean.CodeMsg;
import com.yuanlrc.base.bean.Result;
import com.yuanlrc.base.entity.admin.CoupleBack;
import com.yuanlrc.base.service.admin.CoupleBackService;
import com.yuanlrc.base.util.ValidateEntityUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.ResponseBody;

@RequestMapping("/home/coupleBack")
@Controller
public class HomeCoupleBackController {

    @Autowired
    private CoupleBackService coupleBackService;

    @ResponseBody
    @RequestMapping(value = "/add",method = RequestMethod.POST)
    public Result<Boolean> add(CoupleBack coupleBack){
        //验证实体
        CodeMsg validate = ValidateEntityUtil.validate(coupleBack);
        if (validate.getCode() != CodeMsg.SUCCESS.getCode()){
            return Result.error(validate);
        }

        //符合验证进行保存
        if (null == coupleBackService.save(coupleBack)){
            return Result.error(CodeMsg.ADMIN_COUPLEBACK_ADD_ERROR);
        }
        return Result.success(true);
    }

}
