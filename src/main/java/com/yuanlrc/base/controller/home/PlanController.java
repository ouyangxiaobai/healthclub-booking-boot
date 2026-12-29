package com.yuanlrc.base.controller.home;

import com.yuanlrc.base.bean.CodeMsg;
import com.yuanlrc.base.bean.Result;
import com.yuanlrc.base.entity.admin.PayOrderLog;
import com.yuanlrc.base.entity.admin.People;
import com.yuanlrc.base.entity.admin.Plan;
import com.yuanlrc.base.service.admin.PlanService;
import com.yuanlrc.base.util.SessionUtil;
import com.yuanlrc.base.util.ValidateEntityUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

@RequestMapping("/home/plan")
@Controller
public class PlanController {

    @Autowired
    private PlanService planService;

    @RequestMapping(value = "/add",method = RequestMethod.POST)
    @ResponseBody
    public Result<Long> add(Plan plan){
        People homePeople = SessionUtil.getHomePeople();
        plan.setPeople(homePeople);
        //验证实体
        CodeMsg validate = ValidateEntityUtil.validate(plan);
        if (validate.getCode() != CodeMsg.SUCCESS.getCode()){
            return Result.error(validate);
        }
        //符合验证进行保存
        Plan save = planService.save(plan);
        if (null == save){
            return Result.error(CodeMsg.PLAN_ADD_ERROR);
        }

        return Result.success(save.getId());
    }


    /**
     * 删除
     * @param id
     * @return
     */
    @RequestMapping(value="/delete",method=RequestMethod.POST)
    @ResponseBody
    public Result<Boolean> delete(@RequestParam(name="id",required=true)Long id){
        try {
            planService.deleteById(id);
        } catch (Exception e) {
            return Result.error(CodeMsg.PLAN_DELETE_ERROR);
        }
        return Result.success(true);
    }

}
