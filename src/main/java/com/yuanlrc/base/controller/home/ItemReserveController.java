package com.yuanlrc.base.controller.home;

import com.yuanlrc.base.bean.CodeMsg;
import com.yuanlrc.base.bean.Result;
import com.yuanlrc.base.constant.SessionConstant;
import com.yuanlrc.base.entity.admin.ItemReserve;
import com.yuanlrc.base.entity.admin.People;
import com.yuanlrc.base.service.admin.ItemReserveService;
import com.yuanlrc.base.util.SessionUtil;
import com.yuanlrc.base.util.ValidateEntityUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.ResponseBody;

import java.util.List;

@RequestMapping("/home/itemReserve")
@Controller
public class ItemReserveController {

    @Autowired
    private ItemReserveService itemReserveService;

    @ResponseBody
    @RequestMapping(value = "/add", method = RequestMethod.POST)
    public Result<Boolean> add(ItemReserve itemReserve) {
        //验证实体
        CodeMsg validate = ValidateEntityUtil.validate(itemReserve);
        if (validate.getCode() != CodeMsg.SUCCESS.getCode()) {
            return Result.error(validate);
        }
        //验证是否登录
        People homePeople = SessionUtil.getHomePeople();
        if (null == homePeople) {
            return Result.error(CodeMsg.HOME_HOMEPEOPLE_NULL_ERROR);
        }
        //验证是否已预定
        if (null != itemReserveService.selByItemAndPeopleAndNow(itemReserve.getItem().getId(), homePeople.getId())) {
            return Result.error(CodeMsg.HOME_ITEM_PEOPLE_EXIST);
        }
        itemReserve.setPeople(homePeople);
        //验证符合进行保存
        if (null == itemReserveService.save(itemReserve)) {
            return Result.error(CodeMsg.HOME_ITEMRESERVE_ADD_ERROR);
        }

        return Result.success(true);
    }

}
