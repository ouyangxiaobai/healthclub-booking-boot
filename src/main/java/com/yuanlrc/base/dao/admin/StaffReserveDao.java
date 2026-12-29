package com.yuanlrc.base.dao.admin;

import com.yuanlrc.base.entity.admin.ItemReserve;
import com.yuanlrc.base.entity.admin.StaffReserve;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface StaffReserveDao extends JpaRepository<StaffReserve,Long> {

    @Query(value = "select * from ylrc_staff_reserve where to_days(create_time) = to_days(now())" +
            "and people_id = :peopleId",nativeQuery=true)
    StaffReserve selByPeopleAndNow(@Param("peopleId")Long peopleId);

}
