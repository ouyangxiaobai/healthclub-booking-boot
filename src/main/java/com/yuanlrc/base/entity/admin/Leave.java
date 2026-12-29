package com.yuanlrc.base.entity.admin;

import com.yuanlrc.base.annotion.ValidateEntity;
import lombok.Data;
import lombok.ToString;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import javax.persistence.*;

/**
 * 请假
 * @author Administrator
 *
 */
@Entity
@Table(name="ylrc_leave")
@EntityListeners(AuditingEntityListener.class)
@ToString
@Data
public class Leave extends BaseEntity{

    @ManyToOne
    @JoinColumn(name="staff_id")
    private Staff staff;//请假人


    @ValidateEntity(required = true,errorRequiredMsg = "天数不能为空!",requiredMinValue = true,minValue = 0,errorMinValueMsg = "天数需大于0!",requiredMaxValue = true,maxValue = 500,errorMaxValueMsg = "天数不能大于500")
    @Column(name = "days",nullable = false)
    private Integer days; //天数

    @ValidateEntity(required=true,requiredLeng=true,minLength=1,maxLength=300,errorRequiredMsg="内容不能为空!",errorMinLengthMsg="内容长度需大于1!",errorMaxLengthMsg="内容长度不能大于300!")
    @Column(name="countent",nullable=false,length=306,unique=true)
    private String countent;//内容

}
