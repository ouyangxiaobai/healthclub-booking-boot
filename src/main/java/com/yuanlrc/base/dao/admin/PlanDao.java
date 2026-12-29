package com.yuanlrc.base.dao.admin;

import com.yuanlrc.base.entity.admin.Plan;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PlanDao extends JpaRepository<Plan,Long> {

    List<Plan> findAllByPeopleIdOrderByCreateTimeDesc(Long peopleId);

}
