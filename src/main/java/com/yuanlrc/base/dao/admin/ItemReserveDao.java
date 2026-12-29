package com.yuanlrc.base.dao.admin;

import com.yuanlrc.base.entity.admin.Item;
import com.yuanlrc.base.entity.admin.ItemReserve;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ItemReserveDao extends JpaRepository<ItemReserve,Long> {

    Long countByItem(Item item);

    @Query(value = "select * from ylrc_item_reserve where to_days(create_time) = to_days(now())" +
            "and item_id = :itemId and people_id = :peopleId",nativeQuery=true)
    ItemReserve selByItemAndPeopleAndNow(@Param("itemId") Long itemId, @Param("peopleId")Long peopleId);

    @Query(value = "select * from ylrc_item_reserve where to_days(create_time) = to_days(now())" +
            "and item_id = :itemId",nativeQuery=true)
    List<ItemReserve> selByItemIdAndNow(@Param("itemId")Long itemId);

    @Query(value = "select * from ylrc_item_reserve where to_days(create_time) = to_days(now())" +
            "and people_id = :peopleId",nativeQuery=true)
    List<ItemReserve> selByPeopleIdAndNow(@Param("peopleId")Long peopleId);

    List<ItemReserve> findByItemId(Long itemId);

}
