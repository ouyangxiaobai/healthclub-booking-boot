package com.yuanlrc.base.dao.admin;

import com.yuanlrc.base.entity.admin.Encyclopedia;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface EncyclopediaDao extends JpaRepository<Encyclopedia,Long> {

    @Query("select e from Encyclopedia e where e.id = :id")
    Encyclopedia find(@Param("id")Long id);

    @Query(value = "select * from ylrc_encyclopedia order by create_time asc limit 6",nativeQuery=true)
    List<Encyclopedia> selTop6CreateTimeDesc();

}
