package com.yuanlrc.base.entity.admin;

import com.yuanlrc.base.annotion.ValidateEntity;
import lombok.Data;
import lombok.ToString;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.EntityListeners;
import javax.persistence.Table;

/**
 * 健身房信息
 */
@Entity
@Table(name="ylrc_gym_info")
@EntityListeners(AuditingEntityListener.class)
@ToString
@Data
public class GymInfo extends BaseEntity{

    @ValidateEntity(required=true,requiredLeng=true,minLength=1,maxLength=30,errorRequiredMsg="名称不能为空!",errorMinLengthMsg="名称长度需大于1!",errorMaxLengthMsg="名称长度不能大于30!")
    @Column(name="name",nullable=false,length=33,unique=true)
    private String name;    //健身房名称

    @ValidateEntity(required=true,errorRequiredMsg = "图片不能为空!")
    @Column(name="head_pic",length=128)
    private String headPic;//图片

    @ValidateEntity(required=true,errorRequiredMsg = "电话不能为空")
    @Column(name="mobile",length=15)
    private String mobile;//电话

    @ValidateEntity(required=true,errorRequiredMsg = "地址不能为空")
    @Column(name="address",length=103)
    private String address;//地址


}
