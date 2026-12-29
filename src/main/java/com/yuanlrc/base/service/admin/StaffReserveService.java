package com.yuanlrc.base.service.admin;

import com.yuanlrc.base.bean.PageBean;
import com.yuanlrc.base.dao.admin.StaffReserveDao;
import com.yuanlrc.base.entity.admin.ItemReserve;
import com.yuanlrc.base.entity.admin.People;
import com.yuanlrc.base.entity.admin.StaffReserve;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.*;
import org.springframework.data.domain.Sort.Direction;
import org.springframework.stereotype.Service;

@Service
public class StaffReserveService {

    @Autowired
    private StaffReserveDao staffReserveDao;

    /**
     * 根据教练名称模糊查询全部
     * @param pageBean
     * @param staffReserve
     * @return
     */
    public PageBean<StaffReserve> findAllByLikeStaffName(PageBean<StaffReserve> pageBean, StaffReserve staffReserve) {
        ExampleMatcher withMatcher = ExampleMatcher.matching()
                .withMatcher("people.mobile", ExampleMatcher.GenericPropertyMatchers.contains())
                .withIgnorePaths("staff.sex","people.sex");
        Example<StaffReserve> example = Example.of(staffReserve, withMatcher);
        Sort sort = new Sort(Direction.ASC,"createTime");
        Pageable pageable = PageRequest.of(pageBean.getCurrentPage() - 1, pageBean.getPageSize(),sort);
        Page<StaffReserve> findAll = staffReserveDao.findAll(example, pageable);
        pageBean.setContent(findAll.getContent());
        pageBean.setTotal(findAll.getTotalElements());
        pageBean.setTotalPage(findAll.getTotalPages());
        return pageBean;
    }

    /**
     * 保存/编辑
     * @param staffReserve
     * @return
     */
    public StaffReserve save(StaffReserve staffReserve){
        return staffReserveDao.save(staffReserve);
    }

    /**
     * 根据会员和项目查询
     * @param peopleId
     * @return
     */
    public StaffReserve selByPeopleAndNow(Long peopleId){
        return staffReserveDao.selByPeopleAndNow(peopleId);
    }


}
