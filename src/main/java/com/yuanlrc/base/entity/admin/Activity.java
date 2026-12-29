package com.yuanlrc.base.entity.admin;

import com.yuanlrc.base.annotion.ValidateEntity;
import lombok.Data;
import lombok.ToString;
import net.bytebuddy.asm.Advice;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.EntityListeners;
import javax.persistence.Table;

/**
 * 活动
 */
@Entity
@Table(name="ylrc_activity")
@EntityListeners(AuditingEntityListener.class)
@ToString
@Data
public class Activity extends BaseEntity{

    @ValidateEntity(required=true,errorRequiredMsg = "活动banner图不能为空!")
    @Column(name="banner",length=128)
    private String banner;//活动banner

}
