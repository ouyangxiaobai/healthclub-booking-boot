
package com.yuanlrc.base.service.admin;

import com.yuanlrc.base.bean.PageBean;
import com.yuanlrc.base.dao.admin.ItemDao;
import com.yuanlrc.base.dao.admin.ItemReserveDao;
import com.yuanlrc.base.dao.admin.StaffDao;
import com.yuanlrc.base.entity.admin.Item;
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
public class ItemService {

    @Autowired
    private ItemDao itemDao;

    @Autowired
    private ItemReserveDao itemReserveDao;

    @Autowired
    private StaffDao staffDao;

    /**
     * 根据名称模糊查询全部
     *
     * @param pageBean
     * @param item
     * @return
     */
    public PageBean<Item> findAllByName(PageBean<Item> pageBean, Item item) {

        Specification<Item> specification = (Specification<Item>) (root, criteriaQuery, criteriaBuilder) -> {
            Predicate predicate = criteriaBuilder.equal(root.get("money"),0);
            if (!StringUtils.isEmpty(item.getName())) {
                Predicate nameLike = criteriaBuilder.like(root.get("name"), "%" + item.getName() + "%");
                predicate = criteriaBuilder.and(predicate, nameLike);
            }

            return predicate;
        };
        Pageable pageable = PageRequest.of(pageBean.getCurrentPage() - 1, pageBean.getPageSize());
        Page all = itemDao.findAll(specification, pageable);
        List itemList = all.getContent();
        itemList.forEach(o -> {
            ((Item) o).setReserveCount(itemReserveDao.countByItem((Item) o));
        });
        pageBean.setContent(itemList);
        pageBean.setTotalPage(all.getTotalPages());
        pageBean.setTotal(all.getTotalElements());
        return pageBean;
    }


    /**
     * 根据名称模糊查询全部
     *
     * @param pageBean
     * @param item
     * @return
     */
    public PageBean<Item> findAllByNameSpecification(PageBean<Item> pageBean, Item item) {
        User loginedUser = SessionUtil.getLoginedUser();
        Staff staff = staffDao.findByUserId(loginedUser.getId());
        Specification<Item> specification = (Specification<Item>) (root, criteriaQuery, criteriaBuilder) -> {
            Predicate predicate = criteriaBuilder.equal(root.get("staff").get("id"), staff.getId());

            if (!StringUtils.isEmpty(item.getName())) {
                Predicate nameLike = criteriaBuilder.like(root.get("name"), "%" + item.getName() + "%");
                predicate = criteriaBuilder.and(predicate, nameLike);
            }

            return predicate;
        };

        Pageable pageable = PageRequest.of(pageBean.getCurrentPage() - 1, pageBean.getPageSize());
        Page all = itemDao.findAll(specification, pageable);
        List itemList = all.getContent();
        itemList.forEach(o -> {
            ((Item) o).setReserveCount(itemReserveDao.countByItem((Item) o));
        });
        pageBean.setContent(itemList);
        pageBean.setTotalPage(all.getTotalPages());
        pageBean.setTotal(all.getTotalElements());
        return pageBean;
    }


    /**
     * 判断项目名称是否存在，添加和编辑均可判断
     *
     * @param name
     * @param id
     * @return
     */
    public boolean isExistName(String name, Long id) {
        Item byName = itemDao.findByName(name);
        if (byName != null) {
            //表示用户名存在，接下来判断是否是编辑用户的本身
            if (byName.getId().longValue() != id.longValue()) {
                return true;
            }
        }
        return false;
    }

    /**
     * 查询全部
     *
     * @return
     */
    public List<Item> findAll() {
        return itemDao.findAll();
    }

    /**
     * 查询全部
     *
     * @return
     */
    public List<Item> findAllByMoneyNull() {
        Specification<Item> specification = (Specification<Item>) (root, criteriaQuery, criteriaBuilder) -> {
            Predicate predicate = criteriaBuilder.equal(root.get("money"),0);
            return predicate;
        };
        return itemDao.findAll(specification);
    }


    /**
     * 查询全部
     *
     * @return
     */
    public List<Item> findAllByMoneyNotNull() {
        Specification<Item> specification = (Specification<Item>) (root, criteriaQuery, criteriaBuilder) -> {
            Predicate predicate = criteriaBuilder.notEqual(root.get("money"),0);
            return predicate;
        };
        return itemDao.findAll(specification);
    }


    /**
     * 查询前6条
     *
     * @return
     */
    public List<Item> findTop6By(Integer money) {
        return itemDao.findTop6ByMoney(money);
    }

    /**
     * 保存/编辑
     *
     * @param item
     * @return
     */
    public Item save(Item item) {
        return itemDao.save(item);
    }

    /**
     * 根据id查询
     *
     * @param id
     * @return
     */
    public Item find(Long id) {
        return itemDao.find(id);
    }

    /**
     * 根据id删除
     *
     * @param id
     */
    public void deleteById(Long id) {
        itemDao.deleteById(id);
    }

    /**
     * 获取总数
     *
     * @return
     */
    public Long count() {
        return itemDao.count();
    }

}
