package com.yuanlrc.base.entity.admin;


import com.yuanlrc.base.annotion.ValidateEntity;
import lombok.Data;
import lombok.ToString;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import javax.persistence.*;

/**
 * 回访
 * @author Administrator
 *
 */
@Entity
@Table(name="ylrc_callback")
@EntityListeners(AuditingEntityListener.class)
@ToString
@Data
public class Callback extends BaseEntity{

    @ManyToOne
    @JoinColumn(name="people_id")
    private People people;

    @ValidateEntity(required=true,requiredLeng=true,minLength=1,maxLength=300,errorRequiredMsg="内容不能为空!",errorMinLengthMsg="内容长度需大于1!",errorMaxLengthMsg="内容长度不能大于300!")
    @Column(name="countent",nullable=false,length=306)
    private String countent;//内容

}
