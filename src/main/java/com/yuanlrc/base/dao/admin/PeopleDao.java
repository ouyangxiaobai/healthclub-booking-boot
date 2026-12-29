package com.yuanlrc.base.dao.admin;

import com.yuanlrc.base.entity.admin.People;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PeopleDao extends JpaRepository<People,Long>, JpaSpecificationExecutor<People> {

    @Query("select p from People p where p.id = :id")
    People find(@Param("id")Long id);


    People findByMobile(String mobile);


}
