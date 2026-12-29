package com.yuanlrc.base.entity.admin;

import com.yuanlrc.base.annotion.ValidateEntity;
import lombok.Data;
import lombok.ToString;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import javax.persistence.*;

/**
 * 健身项目预定
 * @author Administrator
 *
 */
@Entity
@Table(name="ylrc_item_reserve")
@EntityListeners(AuditingEntityListener.class)
@ToString
@Data
public class ItemReserve extends BaseEntity{

    @ManyToOne
    @JoinColumn(name="item_id")
    @ValidateEntity(required = true,errorRequiredMsg = "健身项目不能为空!")
    private Item item;

    @ManyToOne
    @JoinColumn(name="people_id")
    private People people;




}
