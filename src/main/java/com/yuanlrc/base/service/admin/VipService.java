package com.yuanlrc.base.service.admin;

import com.yuanlrc.base.bean.PageBean;
import com.yuanlrc.base.dao.admin.VipDao;
import com.yuanlrc.base.entity.admin.Vip;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Example;
import org.springframework.data.domain.ExampleMatcher;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class VipService {

    @Autowired
    private VipDao vipDao;

    /**
     * 根据名称模糊查询全部
     * @param pageBean
     * @param vip
     * @return
     */
    public PageBean<Vip> findAllByName(PageBean<Vip> pageBean,Vip vip){
        ExampleMatcher withMatcher = ExampleMatcher.matching().withMatcher("name", ExampleMatcher.GenericPropertyMatchers.contains());
        Example<Vip> example = Example.of(vip,withMatcher);
        PageRequest page = PageRequest.of(pageBean.getCurrentPage() - 1, pageBean.getPageSize());
        Page<Vip> findAll = vipDao.findAll(example,page);
        pageBean.setContent(findAll.getContent());
        pageBean.setTotalPage(findAll.getTotalPages());
        pageBean.setTotal(findAll.getTotalElements());
        return pageBean;
    }

    /**
     * 总数
     * @return
     */
    public Long count(){
        return vipDao.count();
    }

    /**
     * 查询全部
     * @return
     */
    public List<Vip> findAll(){
        return vipDao.findAll();
    }

    /**
     * 根据id查询
     * @param id
     * @return
     */
    public Vip find(Long id){
        return vipDao.find(id);
    }

    /**
     * 保存/编辑
     * @param vip
     * @return
     */
    public Vip save(Vip vip){
        return vipDao.save(vip);
    }

    /**
     * 根据id删除
     * @param id
     */
    public void deleteById(Long id){
        vipDao.deleteById(id);
    }

}
