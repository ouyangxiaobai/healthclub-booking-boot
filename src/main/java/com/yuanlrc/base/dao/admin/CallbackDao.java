package com.yuanlrc.base.dao.admin;

import com.yuanlrc.base.entity.admin.Callback;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CallbackDao extends JpaRepository<Callback,Long> {

    Callback findByPeopleId(Long id);

}
