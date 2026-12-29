package com.yuanlrc.base.service.admin;

import com.yuanlrc.base.bean.PageBean;
import com.yuanlrc.base.dao.admin.CoupleBackDao;
import com.yuanlrc.base.entity.admin.CoupleBack;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CoupleBackService {

    @Autowired
    private CoupleBackDao coupleBackDao;

    /**
     * 分页查询全部
     * @param pageBean
     * @return
     */
    public PageBean<CoupleBack> findAllPage(PageBean<CoupleBack> pageBean){
        Sort sort = new Sort(Sort.Direction.DESC, "createTime");
        Pageable pageable = PageRequest.of(pageBean.getCurrentPage()-1,pageBean.getPageSize(),sort);
        Page<CoupleBack> all = coupleBackDao.findAll(pageable);
        pageBean.setContent(all.getContent());
        pageBean.setTotal(all.getTotalElements());
        pageBean.setTotalPage(all.getTotalPages());
        return pageBean;
    }

    /**
     * 保存/编辑
     * @param coupleBack
     * @return
     */
    public CoupleBack save(CoupleBack coupleBack){
        return coupleBackDao.save(coupleBack);
    }


    /**
     * 查询全部
     */
    public List<CoupleBack> findAll(){
        return coupleBackDao.findAll();
    }

    /**
     * 根据id查询
     * @param id
     * @return
     */
    public CoupleBack find(Long id){
        return coupleBackDao.find(id);
    }

}
