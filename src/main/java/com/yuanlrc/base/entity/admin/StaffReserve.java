package com.yuanlrc.base.entity.admin;

import com.yuanlrc.base.annotion.ValidateEntity;
import lombok.Data;
import lombok.ToString;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import javax.persistence.*;

/**
 * 预约教练
 * @author Administrator
 *
 */
@Entity
@Table(name="ylrc_staff_reserve")
@EntityListeners(AuditingEntityListener.class)
@ToString
@Data
public class StaffReserve extends BaseEntity{

    @ManyToOne
    @JoinColumn(name="staff_id")
    @ValidateEntity(required = true,errorRequiredMsg = "预约私教不能为空!")
    private Staff staff;

    @ManyToOne
    @JoinColumn(name="people_id")
    private People people;

}
