package com.yuanlrc.base.entity.admin;

import com.yuanlrc.base.annotion.ValidateEntity;
import lombok.Data;
import lombok.ToString;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import javax.persistence.*;

/**
 * 健身器械
 * @author Administrator
 *
 */
@Entity
@Table(name="ylrc_instrument")
@EntityListeners(AuditingEntityListener.class)
@ToString
@Data
public class Instrument extends BaseEntity{

    @ValidateEntity(required=true,errorRequiredMsg = "器材图片不能为空")
    @Column(name="head_pic",length=128)
    private String headPic;//器材主图

    @ValidateEntity(required=true,requiredLeng=true,minLength=1,maxLength=20,errorRequiredMsg="名称不能为空!",errorMinLengthMsg="名称长度需大于1!",errorMaxLengthMsg="名称长度不能大于20!")
    @Column(name="name",nullable=false,length=22)
    private String name;    //器械名称

    @ValidateEntity(required = true,errorRequiredMsg = "数量不能为空!",requiredMinValue = true,minValue = 0,errorMinValueMsg = "数量需大于0!",requiredMaxValue = true,maxValue = 88,errorMaxValueMsg = "数量不能大于88")
    @Column(name="amount",nullable=false)
    private Integer amount; //器械数量

    @ValidateEntity(required=true,requiredLeng=true,minLength=1,maxLength=136,errorRequiredMsg="信息不能为空!",errorMinLengthMsg="信息长度需大于1!",errorMaxLengthMsg="信息长度不能大于136!")
    @Column(name="info")
    @Lob
    private String info; //信息

    @ValidateEntity(required=true,requiredLeng=true,minLength=1,maxLength=500,errorRequiredMsg="使用方法不能为空!",errorMinLengthMsg="使用方法长度需大于1!",errorMaxLengthMsg="使用方法长度不能大于500!")
    @Column(name = "useF")
    @Lob
    private String useF; //使用方法


}
