package com.yuanlrc.base.entity.admin;

import com.yuanlrc.base.annotion.ValidateEntity;
import lombok.Data;
import lombok.ToString;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import javax.persistence.*;

@Entity
@Table(name="ylrc_private_item")
@EntityListeners(AuditingEntityListener.class)
@ToString
@Data
public class PrivateItem extends BaseEntity {

    @ValidateEntity(required=true,errorRequiredMsg = "项目图片不能为空")
    @Column(name="head_pic",length=128)
    private String headPic;//项目图片

    @ValidateEntity(required=true,requiredLeng=true,minLength=1,maxLength=30,errorRequiredMsg="健身项目名称不能为空!",errorMinLengthMsg="健身项目名称长度需大于1!",errorMaxLengthMsg="健身项目名称长度不能大于30!")
    @Column(name="name",nullable=false,length=32)
    private String name;    //健身项目名称

    @ValidateEntity(required=true,requiredLeng=true,minLength=1,maxLength=136,errorRequiredMsg="健身项目内容不能为空!",errorMinLengthMsg="健身项目内容长度需大于1!",errorMaxLengthMsg="健身项目内容长度不能大于136!")
    @Column(name="content",nullable=false)
    @Lob
    private String content; //健身项目内容

    @ValidateEntity(required = true,errorRequiredMsg = "价格不能为空!",requiredMinValue = true,minValue = 0,errorMinValueMsg = "价格需大于0!",requiredMaxValue = true,maxValue = 99999999,errorMaxValueMsg = "价格不能大于99999999")
    @Column(name="money",nullable=false)
    private Integer money;   //价格

    @Transient
    private Long reserveCount;


}
