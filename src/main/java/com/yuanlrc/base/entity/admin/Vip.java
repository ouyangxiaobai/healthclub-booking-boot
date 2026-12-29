package com.yuanlrc.base.entity.admin;

import com.yuanlrc.base.annotion.ValidateEntity;
import lombok.Data;
import lombok.ToString;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import javax.persistence.*;
import java.util.List;

/**
 * 
 * @author Administrator
 *
 */
@Entity
@Table(name="ylrc_vip")
@EntityListeners(AuditingEntityListener.class)
@ToString
@Data
public class Vip extends BaseEntity{

    @ValidateEntity(required=true,requiredLeng=true,minLength=1,maxLength=18,errorRequiredMsg="名称不能为空!",errorMinLengthMsg="名称长度需大于1!",errorMaxLengthMsg="名称长度不能大于18!")
    @Column(name="name",nullable=false,length=20,unique=true)
    private String name;    //会员套餐名称

    @ValidateEntity(required = true,errorRequiredMsg = "月价格不能为空!",requiredMinValue = true,minValue = 0,errorMinValueMsg = "月价格需大于0!",requiredMaxValue = true,maxValue = 99999999,errorMaxValueMsg = "月价格不能大于99999999")
    @Column(name="on_the_price",nullable=false)
    private Integer onThePrice;   //会员套餐月价格

    @ValidateEntity(required = true,errorRequiredMsg = "季度价格不能为空!",requiredMinValue = true,minValue = 0,errorMinValueMsg = "季度价格需大于0!",requiredMaxValue = true,maxValue = 99999999,errorMaxValueMsg = "季度价格不能大于99999999")
    @Column(name="quarter_of_the_price",nullable=false)
    private Integer quarterOfThePrice;   //会员套餐季度价格

    @ValidateEntity(required = true,errorRequiredMsg = "年价格不能为空!",requiredMinValue = true,minValue = 0,errorMinValueMsg = "年价格需大于0!",requiredMaxValue = true,maxValue = 99999999,errorMaxValueMsg = "年价格不能大于99999999")
    @Column(name="in_the_price",nullable=false)
    private Integer inThePrice;   //会员套餐年价格

}
