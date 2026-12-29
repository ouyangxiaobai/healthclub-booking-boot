package com.yuanlrc.base.controller.common;

import com.yuanlrc.base.constant.RuntimeConstant;
import com.yuanlrc.base.entity.admin.Item;
import com.yuanlrc.base.entity.admin.ItemReserve;
import com.yuanlrc.base.entity.admin.PayOrderLog;
import com.yuanlrc.base.entity.admin.Vip;
import com.yuanlrc.base.interceptor.admin.LoginInterceptor;
import com.yuanlrc.base.pay.alipay.AliPay;
import com.yuanlrc.base.service.admin.*;
import org.apache.commons.lang3.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import javax.servlet.http.HttpServletRequest;
import java.math.BigDecimal;
import java.util.Date;
import java.util.List;

@Controller
@RequestMapping("/pay")
public class PayController {

    private Logger log = LoggerFactory.getLogger(PayController.class);


    @Autowired
    private PayOrderLogService payOrderLogService;

    @Autowired
    private PeopleService peopleService;

    @Autowired
    private ItemReserveService itemReserveService;

    @Autowired
    private ItemService itemService;

    /**
     * 支付统一入口
     *
     * @param outTradeNo
     * @param model
     * @return
     */
    @RequestMapping("/toPay")
    public String toPay(@RequestParam(name = "outTradeNo", required = true) String outTradeNo, Model model,Long itemId) {
        PayOrderLog payOrderLog = payOrderLogService.findByOutTradeNo(outTradeNo);
        if (null == payOrderLog) {
            model.addAttribute("msg", "订单编号不存在");
            return RuntimeConstant.RUNTIME_ERROR_VIEW;
        }
        //根据支付记录判断支付方式
        if (payOrderLog.getModeOfPaymen().equals(PayOrderLog.PAY_MODEOFPAYMEN_ALIPAY)) {
            //进入支付宝支付
            String html = AliPay.generatePcPayHtml(payOrderLog);
            model.addAttribute("html", html);
            return "pay/alipay/pc";
        }
        return RuntimeConstant.RUNTIME_ERROR_VIEW;
    }

    /**
     * 支付宝异步通知
     * @param request
     * @return
     */
    @RequestMapping("/alipayNotifyUrl")
    public String alipayNotifyUrl(HttpServletRequest request) {
        //检验异步通知签名是否合法
        log.info("进入支付宝异步通知接口!");
        if (!AliPay.isValid(request)){
            log.error("支付宝签名验证失败!");
            return "fail";
        }
        //表示签名验证成功
        //订单记录号
        String outTradeNo = request.getParameter("out_trade_no");
        //支付平台交易号
        String tradeNo = request.getParameter("trade_no");
        //支付金额
        String totalAmount = request.getParameter("total_amount");
        //支付状态
        String tradeStatus = request.getParameter("trade_status");

        if (StringUtils.isEmpty(outTradeNo) || StringUtils.isEmpty(totalAmount) || StringUtils.isEmpty(tradeStatus)){
            log.error("订单记录号|||支付平台交易号|||支付金额|||支付状态均不能为空!");
            return "fail";
        }

        //表示参数合法,进行业务处理
        PayOrderLog payOrderLog = payOrderLogService.findByOutTradeNo(outTradeNo);
        if (null == payOrderLog){
            log.error("订单编号不存在!");
            return "fail";
        }

        if (payOrderLog.getTotalAmount().compareTo(new BigDecimal(totalAmount)) != 0){
            log.error("支付金额不同![" + totalAmount + "]" + "[" + payOrderLog.getTotalAmount() + "]");
            return "fail";
        }

        payOrderLog.setStatus(PayOrderLog.PAY_STATUS_PAID);
        payOrderLog.setPayTime(new Date());
        payOrderLog.setTradeNo(tradeNo);
        PayOrderLog savePayOrderLog = payOrderLogService.save(payOrderLog);
        if (PayOrderLog.PAY_CONSUMPTIONTYPE_ON_THE_MEMBER.equals(payOrderLog.getConsumptionType()) ||
                PayOrderLog.PAY_CONSUMPTIONTYPE_SEASON_THE_MEMBER.equals(payOrderLog.getConsumptionType())||
                PayOrderLog.PAY_CONSUMPTIONTYPE_IN_THE_MEMBER.equals(payOrderLog.getConsumptionType())){
            peopleService.savePeopleMemberExpirationTime(savePayOrderLog);
        }

        if (PayOrderLog.PAY_ITEM_RESERVE.equals(payOrderLog.getConsumptionType())){
            ItemReserve itemReserve = new ItemReserve();
            Item item = itemService.find(payOrderLog.getItemId());
            itemReserve.setItem(item);
            itemReserve.setPeople(payOrderLog.getPeople());
            itemReserveService.save(itemReserve);
        }

        return "success";
    }

    /**
     * 支付宝同步通知
     * @return
     */
    @RequestMapping("/alipayReturnUrl")
    public String alipayReturnUrl() {
        return "redirect:/home/index/index";
    }

}
