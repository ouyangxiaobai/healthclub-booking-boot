package com.yuanlrc.base.dao.admin;

import com.yuanlrc.base.entity.admin.Activity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface ActivityDao extends JpaRepository<Activity,Long> {

    /**
     * 根据id来查询
     * @param id
     * @return
     */
    @Query("select a from Activity a where a.id = :id")
    Activity find(@Param("id")Long id);

}

