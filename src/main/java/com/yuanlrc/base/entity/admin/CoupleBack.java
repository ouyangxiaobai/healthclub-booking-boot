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
 * 留言
 * @author Administrator
 *
 */
@Entity
@Table(name="ylrc_couple_back")
@EntityListeners(AuditingEntityListener.class)
@ToString
@Data
public class CoupleBack extends BaseEntity{

    @ValidateEntity(required=true,requiredLeng=true,minLength=1,maxLength=300,errorRequiredMsg="内容不能为空!",errorMinLengthMsg="内容长度需大于1!",errorMaxLengthMsg="内容长度不能大于300!")
    @Column(name="countent",nullable=false,length=306)
    private String countent;//内容

    @ValidateEntity(required = true,errorRequiredMsg = "手机号不能为空!",requiredEqualityLeng = true,equalityLength = 11,errorEqualityLengththMsg = "手机号长度必须为11")
    @Column(name="mobile",length=12)
    private String mobile;//手机号

    @ValidateEntity(required=false)
    @Column(name="reply",length=306)
    private String reply;//回复

}
