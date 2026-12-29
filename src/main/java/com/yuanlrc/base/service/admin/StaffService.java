package com.yuanlrc.base.service.admin;

import com.yuanlrc.base.bean.PageBean;
import com.yuanlrc.base.dao.admin.RoleDao;
import com.yuanlrc.base.dao.admin.StaffDao;
import com.yuanlrc.base.dao.admin.UserDao;
import com.yuanlrc.base.entity.admin.Role;
import com.yuanlrc.base.entity.admin.Staff;
import com.yuanlrc.base.entity.admin.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Isolation;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * 职工Service层
 */
@Service
public class StaffService {

    @Autowired
    private StaffDao staffDao;

    @Autowired
    private UserDao userDao;


    /**
     * 根据名称模糊查询全部
     * @param pageBean
     * @param staff
     * @return
     */
    public PageBean<Staff> findAllByLikeName(PageBean<Staff> pageBean,Staff staff){
        ExampleMatcher withMatcher = ExampleMatcher.matching().withMatcher("name", ExampleMatcher.GenericPropertyMatchers.contains());
        withMatcher = withMatcher.withIgnorePaths("sex");
        Example<Staff> example = Example.of(staff, withMatcher);
        Pageable pageable = PageRequest.of(pageBean.getCurrentPage()-1, pageBean.getPageSize());
        Page<Staff> findAll = staffDao.findAll(example, pageable);
        pageBean.setContent(findAll.getContent());
        pageBean.setTotal(findAll.getTotalElements());
        pageBean.setTotalPage(findAll.getTotalPages());
        return pageBean;
    }

    /**
     * 根据用户id查询
     * @param userId
     * @return
     */
    public Staff findByUserId(Long userId){
        return staffDao.findByUserId(userId);
    }

    /**
     * 根据类型查询全部
     * @param type
     * @return
     */
    public List<Staff> findTop5ByType(Integer type){
        return staffDao.findTop5ByType(type);
    }


    /**
     * 根据类型查询全部
     * @param type
     * @return
     */
    public List<Staff> findByType(Integer type){
        return staffDao.findByType(type);
    }


    /**
     * 根据类型查询全部
     * @return
     */
    public List<Staff> findAll(){
        return staffDao.findAll();
    }


    /**
     * 根据类型查询总数
     * @param type
     * @return
     */
    public Long countByType(Integer type){
        return staffDao.countByType(type);
    }

    /**
     * 判断手机号是否存在，添加和编辑均可判断
     * @param mobile
     * @param id
     * @return
     */
    public boolean isExistMobile(String mobile,Long id){
        Staff staff = staffDao.findByMobile(mobile);
        if(staff != null){
            //表示用户名存在，接下来判断是否是编辑用户的本身
            if(staff.getId().longValue() != id.longValue()){
                return true;
            }
        }
        return false;
    }

    /**
     * 保存/编辑
     * @param staff
     * @return
     */
    public Staff save(Staff staff){
        return staffDao.save(staff);
    }


    /**
     * 保存/编辑
     * @param staff
     * @return
     */
    @Transactional(isolation = Isolation.DEFAULT, propagation = Propagation.REQUIRES_NEW, timeout = 15)
    public int saveStaff(Staff staff,User user,Role role){
        int isE = 0;
        try {
            if (staff.getUser() != null){
                user.setPassword(user.getPassword());
                user.setId(staff.getUser().getId());
            }else {
                user.setUsername(staff.getMobile());
            }
            user.setRole(role);
            User saveUser = userDao.save(user);
            staff.setUser(saveUser);
            staffDao.save(staff);
        }catch (Exception e){
            isE = 1;
        }
        return isE;
    }

    /**
     * 根据id查询
     * @param id
     * @return
     */
    public Staff find(Long id){
        return staffDao.find(id);
    }

    /**
     * 根据id删除
     * @param id
     */
    @Transactional(isolation = Isolation.DEFAULT, propagation = Propagation.REQUIRES_NEW, timeout = 15)
    public void deleteById(Long id){
        Staff staff = staffDao.find(id);
        staffDao.deleteById(id);
        userDao.deleteById(staff.getUser().getId());
    }

}
