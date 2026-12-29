package com.yuanlrc.base.entity.admin;

import com.sun.istack.internal.Nullable;
import com.yuanlrc.base.annotion.ValidateEntity;
import com.yuanlrc.base.entity.common.StaticConstants;
import lombok.Data;
import lombok.ToString;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;
import org.springframework.format.annotation.DateTimeFormat;

import javax.persistence.*;
import java.util.Date;

/**
 * 健身房人群实体类
 * @author Administrator
 *
 */
@Entity
@Table(name="ylrc_people")
@EntityListeners(AuditingEntityListener.class)
@ToString
@Data
public class People extends BaseEntity {

    @ValidateEntity(required=true,errorRequiredMsg = "申请单不能为空!")
    @Column(name="head_pic",length=128)
    private String headPic;//申请单

    @ValidateEntity(required = true,errorRequiredMsg = "姓名不能为空!",requiredLeng = true,maxLength = 20,minLength = 1,errorMaxLengthMsg = "姓名长度不能大于20!",errorMinValueMsg = "姓名长度需大于1!")
    @Column(name = "name",nullable = false,length = 22)
    private String name;    //姓名

    @ValidateEntity(required = true,requiredEqualityLeng = true,errorRequiredMsg = "身份证号不能为空!",equalityLength = 18,errorEqualityLengththMsg = "身份证号长度必须为18!")
    @Column(name = "id_number",nullable = false,length = 19,unique = true)
    private String idNumber;    //身份证号

    @ValidateEntity(required = true,errorRequiredMsg = "生日不能为空!")
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    @Temporal(TemporalType.DATE)
    @Column(name = "birthday",nullable = false)
    private Date birthday;  //生日

    @Column(name = "password",length = 30)
    private String password;    //密码

    @ValidateEntity(required = true,errorRequiredMsg = "地址不能为空!",requiredLeng = true,minLength = 1,maxLength = 80,errorMinLengthMsg = "地址长度需大于1!",errorMaxLengthMsg = "地址长度不能大于80!")
    @Column(name = "address",nullable = false,length = 83)
    private String address; //地址

    @ValidateEntity(required = true,requiredEqualityLeng = true,errorRequiredMsg = "手机号不能为空!",equalityLength = 11,errorEqualityLengththMsg = "手机号长度必须为11!")
    @Column(name = "mobile",nullable = false,length = 12)
    private String mobile;//手机号

    @ValidateEntity(required = true,errorRequiredMsg = "年龄不能为空!",requiredMinValue = true,minValue = 0,errorMinValueMsg = "年龄需大于0!",requiredMaxValue = true,maxValue = 100,errorMaxValueMsg = "年龄不能大于100")
    @Column(name = "age",nullable = false)
    private Integer age; //年龄

    @Column(name = "sex",nullable = false)
    private Integer sex = StaticConstants.SEX_UNKONW; //性别 定义于StaticConstants公共常量类

    @ValidateEntity(required = true,errorRequiredMsg = "身高不能为空!",requiredMinValue = true,minValue = 0,errorMinValueMsg = "身高需大于0!",requiredMaxValue = true,maxValue = 300,errorMaxValueMsg = "身高不能大于300")
    @Column(name = "stature",nullable = false)
    private Integer stature; //身高

    @ValidateEntity(required = true,errorRequiredMsg = "体重不能为空!",requiredMinValue = true,minValue = 0,errorMinValueMsg = "体重需大于0!",requiredMaxValue = true,maxValue = 500,errorMaxValueMsg = "体重不能大于500")
    @Column(name = "weight",nullable = false)
    private Integer weight; //体重

    @ValidateEntity(required = true,errorRequiredMsg = "腰围不能为空!",requiredMinValue = true,minValue = 0,errorMinValueMsg = "腰围需大于0!",requiredMaxValue = true,maxValue = 200,errorMaxValueMsg = "腰围不能大于200")
    @Column(name = "waistline",nullable = false)
    private Integer waistline;//腰围

    @Column(name = "body_fat",nullable = false,scale = 2)
    private Double bodyFat; //体脂

    @Column(name = "bmi",nullable = false,scale = 1)
    private Double bmi; //bmi值

    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Temporal(TemporalType.TIMESTAMP)
    @Column(name = "member_expiration_time")
    private Date memberExpirationTime;  //会员到期时间

    @Transient
    private String callbackText;

}
