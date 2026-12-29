package com.yuanlrc.base.dao.admin;

import com.yuanlrc.base.entity.admin.Item;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ItemDao extends JpaRepository<Item,Long> , JpaSpecificationExecutor<Item> {

    @Query("select i from Item i where i.id = :id")
    Item find(@Param("id")Long id);

    List<Item> findTop6ByMoney(Integer money);

    Item findByName(String name);


}

