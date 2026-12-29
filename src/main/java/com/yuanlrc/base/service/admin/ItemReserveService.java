package com.yuanlrc.base.service.admin;

import com.yuanlrc.base.dao.admin.ItemReserveDao;
import com.yuanlrc.base.entity.admin.Item;
import com.yuanlrc.base.entity.admin.ItemReserve;
import com.yuanlrc.base.entity.admin.People;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ItemReserveService {

    @Autowired
    private ItemReserveDao itemReserveDao;

    /**
     * 保存/编辑
     * @param itemReserve
     * @return
     */
    public ItemReserve save(ItemReserve itemReserve){
       return itemReserveDao.save(itemReserve);
    }

    /**
     * 根据项目id查询
     * @param itemId
     * @return
     */
    public List<ItemReserve> findByItemId(Long itemId){
        return itemReserveDao.findByItemId(itemId);
    }

    public void deleteList(List<ItemReserve> list){
        itemReserveDao.deleteAll(list);
    }

    /**
     * 查询今天项目预定人数
     * @param itemId
     * @return
     */
    public List<ItemReserve> selByItemIdAndNow(Long itemId){
        return itemReserveDao.selByItemIdAndNow(itemId);
    }

    /**
     * 根据会员查询今日预定项目
     * @param peopleId
     * @return
     */
    public List<ItemReserve> selByPeopleIdAndNow(Long peopleId){
        return itemReserveDao.selByPeopleIdAndNow(peopleId);
    }

    /**
     * 根据会员和项目查询
     * @param itemId
     * @param peopleId
     * @return
     */
    public ItemReserve selByItemAndPeopleAndNow(Long itemId, Long peopleId){
        return itemReserveDao.selByItemAndPeopleAndNow(itemId,peopleId);
    }


}
