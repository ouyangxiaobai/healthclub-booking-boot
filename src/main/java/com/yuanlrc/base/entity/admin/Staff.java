package com.yuanlrc.base.entity.admin;

import com.yuanlrc.base.annotion.ValidateEntity;
import com.yuanlrc.base.entity.common.StaticConstants;
import lombok.Data;
import lombok.ToString;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import javax.persistence.*;
import java.math.BigDecimal;

/**
 * 工作人员
 * @author Administrator
 *
 */
@Entity
@Table(name="ylrc_staff")
@EntityListeners(AuditingEntityListener.class)
@ToString
@Data
public class Staff extends BaseEntity{

    public static final Integer WORKER = 0; //工作人员
    public static final Integer COACH = 1;  //教练

    @ValidateEntity(required=true,errorRequiredMsg = "头像不能为空!")
    @Column(name="head_pic",length=128)
    private String headPic;//用户头像

    @Column(name = "work_number",nullable = false,length = 30,unique = true,updatable = false)
    private String workNumber;  //工号

    @ValidateEntity(required = true,errorRequiredMsg = "姓名不能为空!",requiredLeng = true,maxLength = 20,minLength = 1,errorMaxLengthMsg = "姓名长度不能大于20!",errorMinValueMsg = "姓名长度需大于1!")
    @Column(name = "name",nullable = false,length = 22)
    private String name;    //姓名

    @ValidateEntity(required = true,errorRequiredMsg = "手机号不能为空!",requiredEqualityLeng = true,equalityLength = 11,errorEqualityLengththMsg = "手机号长度必须为11")
    @Column(name="mobile",length=12,unique = true)
    private String mobile;//手机号

    @ValidateEntity(required = true,errorRequiredMsg = "简介不能为空!",requiredLeng = true,maxLength = 45,minLength = 1,errorMaxLengthMsg = "简介长度不能大于45!",errorMinValueMsg = "简介长度需大于1!")
    @Column(name="intro",length= 48)
    private String intro;//简介

    @Column(name="sex")
    private Integer sex = StaticConstants.SEX_UNKONW;//用户性别 定义于StaticConstants公共常量类

    @ValidateEntity(required = true,errorRequiredMsg = "工资不能为空!",requiredMinValue = true,minValue = 0,errorMinValueMsg = "工资需大于0!",requiredMaxValue = true,maxValue = 99999999,errorMaxValueMsg = "工资不能大于99999999")
    @Column(name="salary",nullable=false)
    private Integer salary; //工资


    @ValidateEntity(required = true,errorRequiredMsg = "类型不能为空!")
    @Column(name="type",nullable=false)
    private Integer type;   //类型

    @ManyToOne
    @JoinColumn(name="user_id")
    private User user; //

}
