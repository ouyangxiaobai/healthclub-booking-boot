package com.yuanlrc.base.dao.admin;

import com.yuanlrc.base.entity.admin.Leave;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;

@Repository
public interface LeaveDao extends JpaRepository<Leave,Long>, JpaSpecificationExecutor<Leave> {

}
