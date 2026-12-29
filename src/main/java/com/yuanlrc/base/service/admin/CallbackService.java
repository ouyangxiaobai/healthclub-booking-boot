package com.yuanlrc.base.service.admin;

import com.yuanlrc.base.dao.admin.CallbackDao;
import com.yuanlrc.base.entity.admin.Callback;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class CallbackService {

    @Autowired
    private CallbackDao callbackDao;


    /**
     * 保存/编辑
     * @param callback
     * @return
     */
    public Callback save(Callback callback){
        return callbackDao.save(callback);
    }

    /**
     * 根据会员id查询
     * @param id
     * @return
     */
    public Callback findByPeopleId(Long id){
        return callbackDao.findByPeopleId(id);
    }

}
