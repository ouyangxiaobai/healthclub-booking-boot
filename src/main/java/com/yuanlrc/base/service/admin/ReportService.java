package com.yuanlrc.base.service.admin;

import com.yuanlrc.base.bean.PageBean;
import com.yuanlrc.base.dao.admin.ReportDao;
import com.yuanlrc.base.entity.admin.CoupleBack;
import com.yuanlrc.base.entity.admin.Report;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

@Service
public class ReportService {

    @Autowired
    private ReportDao reportDao;

    /**
     * 分页查询全部
     * @param pageBean
     * @return
     */
    public PageBean<Report> findAllPage(PageBean<Report> pageBean){
        Sort sort = new Sort(Sort.Direction.DESC, "createTime");
        Pageable pageable = PageRequest.of(pageBean.getCurrentPage()-1,pageBean.getPageSize(),sort);
        Page<Report> all = reportDao.findAll(pageable);
        pageBean.setContent(all.getContent());
        pageBean.setTotal(all.getTotalElements());
        pageBean.setTotalPage(all.getTotalPages());
        return pageBean;
    }

    /**
     * 保存/编辑
     * @param report
     * @return
     */
    public Report save(Report report){
        return reportDao.save(report);
    }

}
