package com.yuanlrc.base.entity.admin;

import com.yuanlrc.base.annotion.ValidateEntity;
import lombok.Data;
import lombok.ToString;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import javax.persistence.*;

/**
 * 举报
 * @author Administrator
 *
 */
@Entity
@Table(name="ylrc_report")
@EntityListeners(AuditingEntityListener.class)
@ToString
@Data
public class Report extends BaseEntity{

    @ValidateEntity(required=true,requiredLeng=true,minLength=1,maxLength=300,errorRequiredMsg="内容不能为空!",errorMinLengthMsg="内容长度需大于1!",errorMaxLengthMsg="内容长度不能大于300!")
    @Column(name="countent",nullable=false,length=306,unique=true)
    private String countent;//内容

    @ManyToOne
    @JoinColumn(name="staff_id")
    @ValidateEntity(required = true,errorRequiredMsg = "举报职员不能为空")
    private Staff staff;//举报职员

}
