package com.yuanlrc.base.service.admin;

import com.yuanlrc.base.bean.PageBean;
import com.yuanlrc.base.dao.admin.EncyclopediaDao;
import com.yuanlrc.base.entity.admin.Encyclopedia;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.*;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EncyclopediaService {

    @Autowired
    private EncyclopediaDao encyclopediaDao;

    /**
     * 根据标题模糊查询全部
     * @param pageBean
     * @param encyclopedia
     * @return
     */
    public PageBean<Encyclopedia> findAllByTitle(PageBean<Encyclopedia> pageBean,Encyclopedia encyclopedia){
        ExampleMatcher withMatcher = ExampleMatcher.matching().withMatcher("title", ExampleMatcher.GenericPropertyMatchers.contains());
        Example example = Example.of(encyclopedia,withMatcher);
        Pageable pageable = PageRequest.of(pageBean.getCurrentPage()-1,pageBean.getPageSize());
        Page all = encyclopediaDao.findAll(example, pageable);
        pageBean.setContent(all.getContent());
        pageBean.setTotal(all.getTotalElements());
        pageBean.setTotalPage(all.getTotalPages());
        return pageBean;
    }

    /**
     * 查询全部
     * @return
     */
    public List<Encyclopedia> findAll(){
        return encyclopediaDao.findAll();
    }

    /**
     * 时间倒叙查询6条
     * @return
     */
    public List<Encyclopedia> selTop6CreateTimeDesc(){
        return encyclopediaDao.selTop6CreateTimeDesc();
    }

    /**
     * 保存/编辑
     * @param encyclopedia
     * @return
     */
    public Encyclopedia save(Encyclopedia encyclopedia){
        return encyclopediaDao.save(encyclopedia);
    }

    /**
     * 根据id查询
     * @param id
     * @return
     */
    public Encyclopedia find(Long id){
        return encyclopediaDao.find(id);
    }

    /**
     * 根据id删除
     * @param id
     */
    public void deleteById(Long id){
        encyclopediaDao.deleteById(id);
    }

}
