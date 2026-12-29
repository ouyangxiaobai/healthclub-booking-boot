package com.yuanlrc.base.service.admin;

import com.yuanlrc.base.dao.admin.GymInfoDao;
import com.yuanlrc.base.entity.admin.GymInfo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class GymInfoService {

    @Autowired
    private GymInfoDao gymInfoDao;

    /**
     * 查询全部
     * @return
     */
    public List<GymInfo> findAll(){
        return gymInfoDao.findAll();
    }

    /**
     * 保存/编辑
     * @param gymInfo
     * @return
     */
    public GymInfo save(GymInfo gymInfo){
        return gymInfoDao.save(gymInfo);
    }

    /**
     * 根据id查询
     * @param id
     * @return
     */
    public GymInfo find(Long id){
        return gymInfoDao.find(id);
    }

    /**
     * 根据id删除
     * @param id
     */
    public void deleteById(Long id){
        gymInfoDao.deleteById(id);
    }

    /**
     * 获取总条数
     * @return
     */
    public Long count(){
        return gymInfoDao.count();
    }

}
