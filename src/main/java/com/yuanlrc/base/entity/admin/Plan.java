package com.yuanlrc.base.entity.admin;


import com.yuanlrc.base.annotion.ValidateEntity;
import lombok.Data;
import lombok.ToString;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import javax.persistence.*;

@Entity
@Table(name="ylrc_plan")
@EntityListeners(AuditingEntityListener.class)
@ToString
@Data
public class Plan extends BaseEntity{

    @ManyToOne
    @JoinColumn(name="people_id")
    private People people;//计划所属会员


    @ValidateEntity(required=true,requiredLeng=true,minLength=1,maxLength=300,errorRequiredMsg="内容不能为空!",errorMinLengthMsg="内容长度需大于1!",errorMaxLengthMsg="内容长度不能大于300!")
    @Column(name="countent",nullable=false,length=306,unique=true)
    private String countent;//内容

}
