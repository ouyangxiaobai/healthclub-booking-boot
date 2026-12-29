package com.yuanlrc.base.dao.admin;

import com.yuanlrc.base.entity.admin.GymInfo;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface GymInfoDao extends JpaRepository<GymInfo,Long> {

    @Query("select gi from GymInfo gi where gi.id = :id")
    GymInfo find(@Param("id") Long id);

}
