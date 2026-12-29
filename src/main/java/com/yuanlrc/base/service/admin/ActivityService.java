package com.yuanlrc.base.service.admin;

import com.yuanlrc.base.bean.PageBean;
import com.yuanlrc.base.dao.admin.ActivityDao;
import com.yuanlrc.base.entity.admin.Activity;
import com.yuanlrc.base.entity.admin.People;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.*;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ActivityService {

    @Autowired
    private ActivityDao activityDao;

    /**
     * 分页查询全部
     * @param pageBean
     * @return
     */
    public PageBean<Activity> findAllPage(PageBean<Activity> pageBean) {
        Pageable pageable = PageRequest.of(pageBean.getCurrentPage() - 1, pageBean.getPageSize());
        Page<Activity> findAll = activityDao.findAll(pageable);
        pageBean.setContent(findAll.getContent());
        pageBean.setTotal(findAll.getTotalElements());
        pageBean.setTotalPage(findAll.getTotalPages());
        return pageBean;
    }

    /**
     * 查询全部
     * @return
     */
    public List<Activity> findAll(){
        return activityDao.findAll();
    }

    /**
     * 保存/编辑
     * @param activity
     * @return
     */
    public Activity save(Activity activity){
        return activityDao.save(activity);
    }

    /**
     * 根据id查询
     * @param id
     * @return
     */
    public Activity find(Long id){
        return activityDao.find(id);
    }

    /**
     * 根据id删除
     * @param id
     * @return
     */
    public void deleteById(Long id){
        activityDao.deleteById(id);
    }

}
