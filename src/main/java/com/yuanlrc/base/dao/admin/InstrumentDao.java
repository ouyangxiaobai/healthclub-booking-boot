package com.yuanlrc.base.dao.admin;

import com.yuanlrc.base.entity.admin.Instrument;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface InstrumentDao extends JpaRepository<Instrument,Long> {

    @Query("select i from Instrument i where i.id = :id")
    Instrument find(@Param("id") Long id);


    Instrument findByName(String name);
}
