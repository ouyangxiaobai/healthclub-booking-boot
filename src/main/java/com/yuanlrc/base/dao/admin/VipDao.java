package com.yuanlrc.base.dao.admin;

import com.yuanlrc.base.entity.admin.Vip;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface VipDao extends JpaRepository<Vip,Long> {

    @Query("select v from Vip v where v.id = :id")
    Vip find(@Param("id")Long id);

}
