package com.yuanlrc.base.entity.admin;

import com.yuanlrc.base.annotion.ValidateEntity;
import lombok.Data;
import lombok.ToString;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;
import org.springframework.format.annotation.DateTimeFormat;

import javax.persistence.*;
import java.math.BigDecimal;
import java.util.Date;

@Entity
@Table(name="ylrc_pay_order_log")
@Data
@ToString
@EntityListeners(AuditingEntityListener.class)
public class PayOrderLog extends BaseEntity {

    public final static Integer PAY_STATUS_WAITING = 0; //等待支付
    public final static Integer PAY_STATUS_PAID = 1; //已支付
    public final static Integer PAY_STATUS_CLOSED = 2;  //已关闭

    public final static Integer PAY_MODEOFPAYMEN_ALIPAY = 0;    //支付宝

    public final static Integer PAY_CONSUMPTIONTYPE_ON_THE_MEMBER = 0;    //月费会员
    public final static Integer PAY_CONSUMPTIONTYPE_SEASON_THE_MEMBER = 1;    //季费会员
    public final static Integer PAY_CONSUMPTIONTYPE_IN_THE_MEMBER = 2;    //年费会员
    public final static Integer PAY_ITEM_RESERVE = 3;    //预定项目


    @Column(name = "out_trade_no",unique = true,length = 68)
    private String outTradeNo;  //订单记录号

    @Column(name = "trade_no",unique = true,length = 68)
    private String tradeNo;  //支付平台交易号

    @ValidateEntity(required = true,errorRequiredMsg = "支付金额不能为空",requiredMinValue = true,minValue = 0,errorMinValueMsg = "支付金额不能小于0")
    @Column(name = "total_amount",nullable = false)
    private BigDecimal totalAmount; //支付金额

    @ValidateEntity(required = true,errorRequiredMsg = "支付订单标题不能为空",requiredLeng = true,maxLength = 256,errorMaxLengthMsg = "支付订单标题长度不能超过256")
    @Column(name = "title",nullable = false,length = 260)
    private String title;//支付订单标题

    @ValidateEntity(requiredLeng = true,maxLength = 128,errorMaxLengthMsg = "支付订单详情长度不能超过128")
    @Column(name = "info",length = 130)
    private String info;//支付订单详情

    @Column(name = "status",nullable = false)
    private Integer status = PAY_STATUS_WAITING;    //支付状态

    @Column(name = "mode_of_paymen",nullable = false)
    private Integer modeOfPaymen; //支付方式

    @ValidateEntity(required = true,errorRequiredMsg = "商品表示不能为空")
    @Column(name = "consumption_type",nullable = false)
    private Integer consumptionType;   //标识系统中的商品

    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Temporal(TemporalType.TIMESTAMP)
    @Column(name = "pay_time")
    private Date payTime;

    @ManyToOne
    @JoinColumn(name="people_id")
    @ValidateEntity(required = true,errorRequiredMsg = "支付会员不能为空")
    private People people;//支付会员

    @Column(name = "item_id")
    private Long itemId;



}
