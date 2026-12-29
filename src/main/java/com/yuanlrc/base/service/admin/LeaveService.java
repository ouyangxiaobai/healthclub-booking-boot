package com.yuanlrc.base.service.admin;

import com.yuanlrc.base.bean.PageBean;
import com.yuanlrc.base.dao.admin.LeaveDao;
import com.yuanlrc.base.dao.admin.StaffDao;
import com.yuanlrc.base.entity.admin.Item;
import com.yuanlrc.base.entity.admin.Leave;
import com.yuanlrc.base.entity.admin.Staff;
import com.yuanlrc.base.entity.admin.User;
import com.yuanlrc.base.util.SessionUtil;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.*;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

import javax.persistence.criteria.Predicate;
import java.util.List;

@Service
public class LeaveService {

    @Autowired
    private LeaveDao leaveDao;

    @Autowired
    private StaffDao staffDao;


    /**
     * 根据名称模糊查询全部
     *
     * @param pageBean
     * @param leave
     * @return
     */
    public PageBean<Leave> findAllByName(PageBean<Leave> pageBean, Leave leave) {
        ExampleMatcher withMatcher = ExampleMatcher.matching()
                .withMatcher("staff.name", ExampleMatcher.GenericPropertyMatchers.contains())
                .withIgnorePaths("staff.sex");
        Example example = Example.of(leave, withMatcher);
        Pageable pageable = PageRequest.of(pageBean.getCurrentPage() - 1, pageBean.getPageSize());
        Page all = leaveDao.findAll(example, pageable);
        pageBean.setContent(all.getContent());
        pageBean.setTotalPage(all.getTotalPages());
        pageBean.setTotal(all.getTotalElements());
        return pageBean;
    }

    /**
     * 根据名称模糊查询全部
     *
     * @param pageBean
     * @return
     */
    public PageBean<Leave> findAllSpecification(PageBean<Leave> pageBean) {
        User loginedUser = SessionUtil.getLoginedUser();
        Staff staff = staffDao.findByUserId(loginedUser.getId());
        Specification<Leave> specification = (Specification<Leave>) (root, criteriaQuery, criteriaBuilder) -> {
            Predicate predicate = criteriaBuilder.equal(root.get("staff").get("id"), staff.getId());

            return predicate;
        };
        Pageable pageable = PageRequest.of(pageBean.getCurrentPage() - 1, pageBean.getPageSize());
        Page<Leave> all = leaveDao.findAll(specification, pageable);
        pageBean.setContent(all.getContent());
        pageBean.setTotalPage(all.getTotalPages());
        pageBean.setTotal(all.getTotalElements());
        return pageBean;
    }

    /**
     * 保存/编辑
     * @param leave
     * @return
     */
    public Leave save(Leave leave){
        return leaveDao.save(leave);
    }

    /**
     * 根据id删除
     *
     * @param id
     */
    public void deleteById(Long id) {
        leaveDao.deleteById(id);
    }



}
