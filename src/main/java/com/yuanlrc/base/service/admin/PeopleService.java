package com.yuanlrc.base.service.admin;

import com.yuanlrc.base.bean.CodeMsg;
import com.yuanlrc.base.bean.PageBean;
import com.yuanlrc.base.bean.Result;
import com.yuanlrc.base.constant.SessionConstant;
import com.yuanlrc.base.dao.admin.PeopleDao;
import com.yuanlrc.base.entity.admin.*;
import com.yuanlrc.base.util.SessionUtil;
import com.yuanlrc.base.util.StringUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.*;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Isolation;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import javax.persistence.criteria.Expression;
import javax.persistence.criteria.Predicate;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

@Service
public class PeopleService {

    @Autowired
    private PeopleDao peopleDao;

    /**
     * 根据手机号模糊查询全部
     *
     * @param pageBean
     * @param people
     * @return
     */
    public PageBean<People> findAllByLikeMobile(PageBean<People> pageBean, People people) {
        ExampleMatcher withMatcher = ExampleMatcher.matching()
                .withMatcher("mobile", ExampleMatcher.GenericPropertyMatchers.contains())
                .withIgnorePaths("sex");
        Example<People> example = Example.of(people, withMatcher);
        Pageable pageable = PageRequest.of(pageBean.getCurrentPage() - 1, pageBean.getPageSize());
        Page<People> findAll = peopleDao.findAll(example, pageable);
        pageBean.setContent(findAll.getContent());
        pageBean.setTotal(findAll.getTotalElements());
        pageBean.setTotalPage(findAll.getTotalPages());
        return pageBean;
    }

    /**
     * 查询过期会员
     *
     * @param pageBean
     * @return
     */
    public PageBean<People> findAllByTime(PageBean<People> pageBean) {
        SimpleDateFormat tempDate = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        String datetime = tempDate.format(new java.util.Date());
        Specification<People> specification = (Specification<People>) (root, criteriaQuery, criteriaBuilder) -> {
            Predicate predicate = criteriaBuilder.lessThan(root.get("memberExpirationTime"),new Date());

            return predicate;
        };
        Pageable pageable = PageRequest.of(pageBean.getCurrentPage() - 1, pageBean.getPageSize());
        Page<People> findAll = peopleDao.findAll(specification, pageable);
        pageBean.setContent(findAll.getContent());
        pageBean.setTotal(findAll.getTotalElements());
        pageBean.setTotalPage(findAll.getTotalPages());
        return pageBean;
    }


    /**
     * 查询全部
     *
     * @return
     */
    public List<People> findAll() {
        return peopleDao.findAll();
    }


    /**
     * 根据手机号查询
     *
     * @param mobile
     * @return
     */
    public People findByMobile(String mobile) {
        return peopleDao.findByMobile(mobile);
    }

    /**
     * 保存/编辑
     *
     * @param people
     * @return
     */
    public People save(People people) {
        return peopleDao.save(people);
    }

    /**
     * 判断手机号是否存在
     *
     * @param mobile
     * @param id
     * @return
     */
    public boolean isExistMobile(String mobile, Long id) {
        People people = peopleDao.findByMobile(mobile);
        if (people != null) {
            //表示用户名存在，接下来判断是否是编辑用户的本身
            if (people.getId().longValue() != id.longValue()) {
                return true;
            }
        }
        return false;
    }

    /**
     * 根据id查询
     *
     * @param id
     * @return
     */
    public People find(Long id) {
        return peopleDao.find(id);
    }


    /**
     * 保存/编辑
     *
     * @param
     * @return
     */
    public void savePeopleMemberExpirationTime(PayOrderLog payOrderLog) {
        People people = peopleDao.find(payOrderLog.getPeople().getId());
        Date memberExpirationTime = people.getMemberExpirationTime();

        //月费会员充值
        if (PayOrderLog.PAY_CONSUMPTIONTYPE_ON_THE_MEMBER.equals(payOrderLog.getConsumptionType())) {
            if (memberExpirationTime == null || StringUtil.dateCompare(StringUtil.dateToStrLong(people.getMemberExpirationTime()))) {
                people.setMemberExpirationTime(StringUtil.plusDay(30, payOrderLog.getPayTime()));
            }else {
                people.setMemberExpirationTime(StringUtil.plusDay(30, people.getMemberExpirationTime()));
            }

        }

        //季度会员充值
        if (PayOrderLog.PAY_CONSUMPTIONTYPE_SEASON_THE_MEMBER.equals(payOrderLog.getConsumptionType())) {
            if (memberExpirationTime == null || StringUtil.dateCompare(StringUtil.dateToStrLong(people.getMemberExpirationTime()))) {
                people.setMemberExpirationTime(StringUtil.plusDay(91, payOrderLog.getPayTime()));
            } else {
                people.setMemberExpirationTime(StringUtil.plusDay(91, people.getMemberExpirationTime()));
            }

        }

        //年费费会员充值
        if (PayOrderLog.PAY_CONSUMPTIONTYPE_IN_THE_MEMBER.equals(payOrderLog.getConsumptionType())) {
            if (memberExpirationTime == null || StringUtil.dateCompare(StringUtil.dateToStrLong(people.getMemberExpirationTime()))) {
                people.setMemberExpirationTime(StringUtil.plusDay(365, payOrderLog.getPayTime()));
            } else {
                people.setMemberExpirationTime(StringUtil.plusDay(365, people.getMemberExpirationTime()));
            }

        }
         peopleDao.save(people);

    }


    /**
     * 根据id删除
     *
     * @param id
     */
    public void delete(Long id) {
        peopleDao.deleteById(id);
    }

    /**
     * 获取会员总数
     * @return
     */
    public Long count(){
       return peopleDao.count();
    }

}
