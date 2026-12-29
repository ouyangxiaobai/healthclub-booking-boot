package com.yuanlrc.base.dao.admin;

import com.yuanlrc.base.entity.admin.PayOrderLog;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PayOrderLogDao extends JpaRepository<PayOrderLog,Long> {

    @Query("select pol from PayOrderLog pol where pol.id = :id")
    PayOrderLog find(@Param("id")Long id);

    PayOrderLog findByOutTradeNo(String outTradeNo);

    PayOrderLog findByTradeNo(String tradeNo);

    List<PayOrderLog> findByPeopleIdAndStatusOrderByCreateTimeDesc(Long peopleId,Integer status);

}
