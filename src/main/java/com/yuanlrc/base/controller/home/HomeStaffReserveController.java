package com.yuanlrc.base.controller.home;

import com.yuanlrc.base.bean.CodeMsg;
import com.yuanlrc.base.bean.Result;
import com.yuanlrc.base.constant.SessionConstant;
import com.yuanlrc.base.entity.admin.ItemReserve;
import com.yuanlrc.base.entity.admin.People;
import com.yuanlrc.base.entity.admin.StaffReserve;
import com.yuanlrc.base.service.admin.StaffReserveService;
import com.yuanlrc.base.service.admin.StaffService;
import com.yuanlrc.base.util.SessionUtil;
import com.yuanlrc.base.util.StringUtil;
import com.yuanlrc.base.util.ValidateEntityUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.ResponseBody;

import javax.servlet.http.HttpSession;

@Controller
@RequestMapping("/home/staffReserve")
public class HomeStaffReserveController {

    @Autowired
    private StaffReserveService staffReserveService;

    @ResponseBody
    @RequestMapping(value = "/add", method = RequestMethod.POST)
    public Result<Boolean> add(StaffReserve staffReserve) {
        //验证实体
        CodeMsg validate = ValidateEntityUtil.validate(staffReserve);
        if (validate.getCode() != CodeMsg.SUCCESS.getCode()) {
            return Result.error(validate);
        }
        //验证是否登录
        People homePeople = SessionUtil.getHomePeople();
        if (null == homePeople) {
            return Result.error(CodeMsg.HOME_HOMEPEOPLE_NULL_ERROR_TWO);
        }

        //验证是否是会员
        if (null == homePeople.getMemberExpirationTime()){
            return Result.error(CodeMsg.HOME_HOMEPEOPLE_EXPIRATIONTIME_NULL_ERROR);
        }

        //验证会员是否到期
        String strMemberExpirationTime = StringUtil.dateToStrLong(homePeople.getMemberExpirationTime());
        if (StringUtil.dateCompare(strMemberExpirationTime)){
            return Result.error(CodeMsg.HOME_HOMEPEOPLE_EXPIRATIONTIME_PAST_DUE_ERROR);
        }

        //验证是否已预定
        if (null != staffReserveService.selByPeopleAndNow(homePeople.getId())) {
            return Result.error(CodeMsg.HOME_ITEM_PEOPLE_EXIST_TWO);
        }
        staffReserve.setPeople(homePeople);
        //验证符合进行保存
        if (null == staffReserveService.save(staffReserve)) {
            return Result.error(CodeMsg.HOME_STAFFRESERVE_ADD_ERROR);
        }

        return Result.success(true);
    }

}
