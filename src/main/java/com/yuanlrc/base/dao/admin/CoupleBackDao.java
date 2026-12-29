package com.yuanlrc.base.dao.admin;

import com.yuanlrc.base.entity.admin.CoupleBack;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface CoupleBackDao extends JpaRepository<CoupleBack,Long> {

    @Query("select cb from CoupleBack cb where cb.id = :id")
    CoupleBack find(@Param("id")Long id);

}
