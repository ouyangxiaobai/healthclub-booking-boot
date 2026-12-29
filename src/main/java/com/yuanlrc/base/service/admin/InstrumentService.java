package com.yuanlrc.base.service.admin;

import com.yuanlrc.base.bean.PageBean;
import com.yuanlrc.base.dao.admin.InstrumentDao;
import com.yuanlrc.base.entity.admin.Instrument;
import com.yuanlrc.base.entity.admin.Item;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.*;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class InstrumentService {

    @Autowired
    private InstrumentDao instrumentDao;

    /**
     * 根据名称模糊查询全部
     * @param pageBean
     * @param instrument
     * @return
     */
    public PageBean<Instrument> findAllByName(PageBean<Instrument> pageBean,Instrument instrument){
        ExampleMatcher withMatcher = ExampleMatcher.matching().withMatcher("name", ExampleMatcher.GenericPropertyMatchers.contains());
        Example<Instrument> example = Example.of(instrument,withMatcher);
        Pageable pageable = PageRequest.of(pageBean.getCurrentPage()-1,pageBean.getPageSize());
        Page<Instrument> all = instrumentDao.findAll(example, pageable);
        pageBean.setContent(all.getContent());
        pageBean.setTotal(all.getTotalElements());
        pageBean.setTotalPage(all.getTotalPages());
        return pageBean;
    }

    /**
     * 判断器材名称是否存在，添加和编辑均可判断
     * @param name
     * @param id
     * @return
     */
    public boolean isExistName(String name,Long id){
        Instrument byName = instrumentDao.findByName(name);
        if(byName != null){
            //表示用户名存在，接下来判断是否是编辑用户的本身
            if(byName.getId().longValue() != id.longValue()){
                return true;
            }
        }
        return false;
    }

    /**
     * 查询全部
     * @return
     */
    public List<Instrument> findAll(){
        return instrumentDao.findAll();
    }

    /**
     * 保存/编辑
     * @param instrument
     * @return
     */
    public Instrument save(Instrument instrument){
        return instrumentDao.save(instrument);
    }

    /**
     * 根据id查询
     * @param id
     * @return
     */
    public Instrument find(Long id){
        return instrumentDao.find(id);
    }

    /**
     * 根据id删除
     * @param id
     */
    public void deleteById(Long id){
        instrumentDao.deleteById(id);
    }

}
