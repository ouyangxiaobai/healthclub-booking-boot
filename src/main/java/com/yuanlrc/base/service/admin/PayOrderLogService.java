package com.yuanlrc.base.service.admin;

import com.yuanlrc.base.bean.PageBean;
import com.yuanlrc.base.dao.admin.PayOrderLogDao;
import com.yuanlrc.base.entity.admin.PayOrderLog;
import com.yuanlrc.base.entity.admin.Vip;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.*;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PayOrderLogService {

    @Autowired
    private PayOrderLogDao payOrderLogDao;

    /**
     * 根据会员id查询
     * @param peopleId
     * @return
     */
    public List<PayOrderLog> findByPeopleIdAndStatusOrderByCreateTimeDesc(Long peopleId,Integer status){
        return payOrderLogDao.findByPeopleIdAndStatusOrderByCreateTimeDesc(peopleId,status);
    }

    /**
     * 根据名称模糊查询全部
     * @param pageBean
     * @param payOrderLog
     * @return
     */
    public PageBean<PayOrderLog> findAllByPeopleMobile(PageBean<PayOrderLog> pageBean, PayOrderLog payOrderLog){
        ExampleMatcher withMatcher = ExampleMatcher.matching()
                .withMatcher("people.mobile", ExampleMatcher.GenericPropertyMatchers.contains())
                .withIgnorePaths("people.sex","status");
        Example<PayOrderLog> example = Example.of(payOrderLog,withMatcher);
        Sort sort = new Sort(Sort.Direction.DESC, "createTime");
        PageRequest page = PageRequest.of(pageBean.getCurrentPage() - 1, pageBean.getPageSize(),sort);
        Page<PayOrderLog> findAll = payOrderLogDao.findAll(example,page);
        pageBean.setContent(findAll.getContent());
        pageBean.setTotalPage(findAll.getTotalPages());
        pageBean.setTotal(findAll.getTotalElements());
        return pageBean;
    }

    /**
     * 根据id查询
     * @param id
     * @return
     */
    public PayOrderLog find(Long id){
        return payOrderLogDao.find(id);
    }

    /**
     * 根据订单记录号查询
     * @param outTradeNo
     * @return
     */
    public PayOrderLog findByOutTradeNo(String outTradeNo){
        return payOrderLogDao.findByOutTradeNo(outTradeNo);
    }

    /**
     * 根据支付平台交易号查询
     * @param tradeNo
     * @return
     */
    public PayOrderLog findByTradeNo(String tradeNo){
        return payOrderLogDao.findByTradeNo(tradeNo);
    }

    /**
     * 添加/编辑
     * @param payOrderLog
     * @return
     */
    public PayOrderLog save(PayOrderLog payOrderLog){
        return payOrderLogDao.save(payOrderLog);
    }

}
