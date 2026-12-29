package com.yuanlrc.base.dao.admin;

import com.yuanlrc.base.entity.admin.Report;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ReportDao extends JpaRepository<Report,Long> {
}
