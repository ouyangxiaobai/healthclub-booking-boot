package com.yuanlrc.base.dao.admin;

import com.yuanlrc.base.entity.admin.Staff;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * 职工Dao层
 */
@Repository
public interface StaffDao extends JpaRepository<Staff,Long> {

    @Query("select s from Staff s where s.id = :id")
    Staff find(@Param("id")Long id);

    /**
     * 根据手机号查询
     * @param mobile
     * @return
     */
    Staff findByMobile(String mobile);

    List<Staff> findByType(Integer type);

    List<Staff> findTop5ByType(Integer type);

    Long countByType(Integer type);

    Staff findByUserId(Long userId);

}
