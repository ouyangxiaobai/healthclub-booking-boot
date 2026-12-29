package com.yuanlrc.base.entity.admin;

import com.yuanlrc.base.annotion.ValidateEntity;
import lombok.Data;
import lombok.ToString;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import javax.persistence.*;

/**
 * 健身百科
 * @author Administrator
 *
 */
@Entity
@Table(name="ylrc_encyclopedia")
@EntityListeners(AuditingEntityListener.class)
@ToString
@Data
public class Encyclopedia extends BaseEntity{

    @ValidateEntity(required=true,requiredLeng=true,minLength=1,maxLength=20,errorRequiredMsg="标题不能为空!",errorMinLengthMsg="标题长度需大于1!",errorMaxLengthMsg="标题长度不能大于20!")
    @Column(name="title",nullable=false,length=22)
    private String title;   //标题

    @ValidateEntity(required=true,requiredLeng=true,minLength=1,maxLength=3000,errorRequiredMsg="内容不能为空!",errorMinLengthMsg="内容长度需大于1!",errorMaxLengthMsg="内容长度不能大于3000!")
    @Column(name="content",nullable=false)
    @Lob
    private String content; //内容

}
