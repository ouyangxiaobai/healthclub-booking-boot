package com.yuanlrc.base.controller.home;

import com.yuanlrc.base.bean.CodeMsg;
import com.yuanlrc.base.bean.Result;
import com.yuanlrc.base.constant.SessionConstant;
import com.yuanlrc.base.entity.admin.*;
import com.yuanlrc.base.service.admin.*;
import com.yuanlrc.base.util.SessionUtil;
import com.yuanlrc.base.util.StringUtil;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import javax.xml.ws.Action;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

@Controller
@RequestMapping("/home/login")
public class HomeLoginController {

    @Autowired
    private PeopleService peopleService;

    @Autowired
    private ItemReserveService itemReserveService;

    @Autowired
    private StaffReserveService staffReserveService;

    @Autowired
    private VipService vipService;


    @Autowired
    private PayOrderLogService payOrderLogService;

    /**
     * 登录
     * @param mobile
     * @param idNumber
     * @return
     */
    @RequestMapping(value = "/login", method = RequestMethod.POST)
    @ResponseBody
    public Result<Boolean> login(String mobile,String password) {
        //验证格式是否正确
        if (StringUtils.isEmpty(password)){
            return Result.error(CodeMsg.HOME_LOGIN_PASSWORD_ERROR);
        }

        //验证手机号
        People byMobilePeople = peopleService.findByMobile(mobile);
        if (byMobilePeople == null) {
            return Result.error(CodeMsg.HOME_LOGIN_NO_EXIST);
        }

        //比对密码
        if (!byMobilePeople.getPassword().equals(password)) {
            return Result.error(CodeMsg.HOME_LOGIN_PASSOWRD1_NO_EXIST);
        }

        //登录成功将会员信息放入Session中
        if (null != byMobilePeople.getMemberExpirationTime()){
            String strMemberExpirationTime = StringUtil.dateToStrLong(byMobilePeople.getMemberExpirationTime());
            if (StringUtil.dateCompare(strMemberExpirationTime)){
                byMobilePeople.setMemberExpirationTime(null);
            }
        }
        SessionUtil.set(SessionConstant.SESSION_HOME_USER_LOGIN_KEY, byMobilePeople);
        SessionUtil.set(SessionConstant.SESSION_HOME_ITEM_RESERVE_KEY,itemReserveService.selByPeopleIdAndNow(byMobilePeople.getId()));
        SessionUtil.set(SessionConstant.SESSION_HOME_STAFF_RESERVE_KEY,staffReserveService.selByPeopleAndNow(byMobilePeople.getId()));
        SessionUtil.set(SessionConstant.SESSION_HOME_PAY_LOG_KEY,payOrderLogService.findByPeopleIdAndStatusOrderByCreateTimeDesc(byMobilePeople.getId(),PayOrderLog.PAY_STATUS_PAID));

        List<Vip> allVip = vipService.findAll();
        if (null != allVip && !allVip.isEmpty()){
            SessionUtil.set(SessionConstant.SESSION_VIP_KEY,allVip.get(0));
        }else {
            SessionUtil.set(SessionConstant.SESSION_VIP_KEY,null);
        }
        return Result.success(true);
    }

    /**
     * 忘记密码
     * @param mobile
     * @return
     */
    @RequestMapping(value = "/updatePassword", method = RequestMethod.POST)
    @ResponseBody
    public Result<Boolean> updatePassword(String mobile,String password,String passwordNew,String idNumber) {
        //验证格式是否正确
        if (StringUtils.isEmpty(password)){
            return Result.error(CodeMsg.HOME_LOGIN_PASSWORD_ERROR);
        }

        //验证格式是否正确
        if (StringUtils.isEmpty(passwordNew)){
            return Result.error(CodeMsg.HOME_LOGIN_PASSWORD_ERROR);
        }

        //验证手机号
        People byMobilePeople = peopleService.findByMobile(mobile);
        if (byMobilePeople == null) {
            return Result.error(CodeMsg.HOME_LOGIN_NO_EXIST);
        }

        if (!byMobilePeople.getIdNumber().equals(idNumber)){
            return Result.error(CodeMsg.HOME_LOGIN_IDNUMBER_NO_EXIST);
        }

        if (!password.equals(passwordNew)){
            return Result.error(CodeMsg.HOME_LOGIN_PASSWORD_EQ_ERROR);
        }

        byMobilePeople.setPassword(passwordNew);

        if (peopleService.save(byMobilePeople) == null){
            return Result.error(CodeMsg.HOME_UPDATE_PASSOWRD1_NO_EXIST);
        }

        return Result.success(true);
    }

    /**
     * 修改密码
     * @return
     */
    @RequestMapping(value = "/updatePasswordUp", method = RequestMethod.POST)
    @ResponseBody
    public Result<Boolean> updatePasswordUp(String formerPassword,String password,String passwordNew) {
        //验证格式是否正确
        if (StringUtils.isEmpty(formerPassword)){
            return Result.error(CodeMsg.HOME_LOGIN_PASSWORD_ERROR);
        }

        //验证格式是否正确
        if (StringUtils.isEmpty(password)){
            return Result.error(CodeMsg.HOME_LOGIN_PASSWORD_ERROR);
        }

        //验证格式是否正确
        if (StringUtils.isEmpty(passwordNew)){
            return Result.error(CodeMsg.HOME_LOGIN_PASSWORD_ERROR);
        }

        People homePeople = SessionUtil.getHomePeople();

        if (homePeople == null) {
            return Result.error(CodeMsg.HOME_LOGIN_NO_EXIST);
        }

        if (!formerPassword.equals(homePeople.getPassword())){
            return Result.error(CodeMsg.HOME_LOGIN_PASSWORD_EQ1_ERROR);
        }

        if (!password.equals(passwordNew)){
            return Result.error(CodeMsg.HOME_LOGIN_PASSWORD_EQ_ERROR);
        }

        homePeople.setPassword(passwordNew);

        if (peopleService.save(homePeople) == null){
            return Result.error(CodeMsg.HOME_UPDATE_PASSOWRD11_NO_EXIST);
        }

        return Result.success(true);
    }


    /**
     * 退出
     * @return
     */
    @RequestMapping(value = "/logout")
    public String logout() {
        People homePeople = SessionUtil.getHomePeople();
        if(homePeople != null){
            SessionUtil.set(SessionConstant.SESSION_HOME_USER_LOGIN_KEY, null);
            SessionUtil.set(SessionConstant.SESSION_VIP_KEY,null);
            SessionUtil.set(SessionConstant.SESSION_HOME_ITEM_RESERVE_KEY,null);
            SessionUtil.set(SessionConstant.SESSION_HOME_STAFF_RESERVE_KEY,null);
        }
        return "redirect:/home/index/index";
    }


}
