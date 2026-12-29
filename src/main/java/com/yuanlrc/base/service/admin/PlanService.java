package com.yuanlrc.base.service.admin;

import com.yuanlrc.base.dao.admin.PlanDao;
import com.yuanlrc.base.entity.admin.Plan;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PlanService {

    @Autowired
    private PlanDao planDao;

    /**
     * 保存/编辑
     * @param plan
     * @return
     */
    public Plan save(Plan plan){
        return planDao.save(plan);
    }

    /**
     * 根据会员id倒序查询
     * @param peopleId
     * @return
     */
    public List<Plan> findAllByPeopleIdOrderByCreateTimeDesc(Long peopleId){
        return planDao.findAllByPeopleIdOrderByCreateTimeDesc(peopleId);
    };


    /**
     * 根据id删除
     * @param id
     */
    public void deleteById(Long id){
        planDao.deleteById(id);
    }


}
