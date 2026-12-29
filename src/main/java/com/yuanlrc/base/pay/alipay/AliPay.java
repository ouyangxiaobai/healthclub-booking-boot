package com.yuanlrc.base.pay.alipay;

import com.alibaba.fastjson.JSONObject;
import com.alipay.api.AlipayApiException;
import com.alipay.api.AlipayClient;
import com.alipay.api.DefaultAlipayClient;
import com.alipay.api.internal.util.AlipaySignature;
import com.alipay.api.request.AlipayTradePagePayRequest;
import com.yuanlrc.base.config.AlipayConfig;
import com.yuanlrc.base.entity.admin.PayOrderLog;

import javax.servlet.http.HttpServletRequest;
import java.util.HashMap;
import java.util.Map;

public class AliPay {

    /**
     * 支付宝pc端支付
     *
     * @param payOrderLog
     * @return
     */
    public static String generatePcPayHtml(PayOrderLog payOrderLog) {
        //获得初始化的AlipayClient
        AlipayClient alipayClient = new DefaultAlipayClient(AlipayConfig.GATEWAY_URL,
                AlipayConfig.APP_ID, AlipayConfig.MERCHANT_PRIVATE_KEY,
                "json", AlipayConfig.CHARSET, AlipayConfig.ALIPAY_PUBLIC_KEY, AlipayConfig.SIGN_TYPE);
        //设置请求参数
        AlipayTradePagePayRequest alipayRequest = new AlipayTradePagePayRequest();
        alipayRequest.setReturnUrl(AlipayConfig.RETURN_URL);  //设置同步回调通知
        alipayRequest.setNotifyUrl(AlipayConfig.NOTIFY_URL);  //设置异步回调通知

        //藏剑支付参数Map用于存放参数转换成JSON
        HashMap<String, String> param = new HashMap<>();
        //商户订单号，商户网站订单系统中唯一订单号，必填
        param.put("out_trade_no", payOrderLog.getOutTradeNo());
        //付款金额，必填
        param.put("total_amount", payOrderLog.getTotalAmount().toString());
        //订单名称，必填
        param.put("subject", payOrderLog.getTitle());
        //商品描述，可空
        param.put("body", payOrderLog.getInfo());
        param.put("product_code", "FAST_INSTANT_TRADE_PAY");
        //设置支付参数
        alipayRequest.setBizContent(JSONObject.toJSONString(param));
        //请求
        String html = null;
        try {
            html = alipayClient.pageExecute(alipayRequest).getBody();
        } catch (AlipayApiException e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
        }
        return html;
    }

    /**
     * 验证支付宝异步通知签名是否合法
     * @param request
     * @return
     */
    public static boolean isValid(HttpServletRequest request){
        //获取支付宝POST过来反馈信息
        Map<String,String> params = new HashMap<String,String>();
        Map<String,String[]> requestParams = request.getParameterMap();
        for(String str :requestParams.keySet()){
            String name = str;
            String[] values = (String[]) requestParams.get(name);
            String valueStr = "";
            for (int i = 0; i < values.length; i++) {
                valueStr = (i == values.length - 1) ? valueStr + values[i] : valueStr + values[i] + ",";
            }
            params.put(name, valueStr);
        }

        try {
            return AlipaySignature.rsaCheckV1(params, AlipayConfig.ALIPAY_PUBLIC_KEY, AlipayConfig.CHARSET, AlipayConfig.SIGN_TYPE);
        } catch (AlipayApiException e) {
            e.printStackTrace();
        }

        return false;
    }

}
