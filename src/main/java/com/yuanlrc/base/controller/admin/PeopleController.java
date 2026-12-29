package com.yuanlrc.base.controller.admin;

import com.yuanlrc.base.bean.CodeMsg;
import com.yuanlrc.base.bean.PageBean;
import com.yuanlrc.base.bean.Result;
import com.yuanlrc.base.dao.admin.PeopleDao;
import com.yuanlrc.base.entity.admin.People;
import com.yuanlrc.base.entity.common.StaticConstants;
import com.yuanlrc.base.service.admin.OperaterLogService;
import com.yuanlrc.base.service.admin.PeopleService;
import com.yuanlrc.base.service.admin.PlanService;
import com.yuanlrc.base.util.SessionUtil;
import com.yuanlrc.base.util.ValidateEntityUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import java.math.BigDecimal;
import java.text.DecimalFormat;

@RequestMapping("/admin/people")
@Controller
public class PeopleController {

    @Autowired
    private PeopleService peopleService;

    @Autowired
    private OperaterLogService operaterLogService;

    @Autowired
    private PlanService planService;


    @RequestMapping("/list")
    public String list(PageBean<People> pageBean, People people, Model model){
        model.addAttribute("title","会员列表");
        model.addAttribute("mobile",people.getMobile());
        model.addAttribute("pageBean",peopleService.findAllByLikeMobile(pageBean,people));
        return "admin/people/list";
    }

    /**
     * 进入保存页面
     * @return
     */
    @RequestMapping(value = "/add",method = RequestMethod.GET)
    public String add(){
        return "admin/people/add";
    }

    /**
     * 表单验证进行保存
     * @param people
     * @return
     */
    @RequestMapping(value = "/add",method = RequestMethod.POST)
    @ResponseBody
    public Result<Boolean> add(People people){
        //进行实体校验
        CodeMsg validate = ValidateEntityUtil.validate(people);
        if (validate.getCode() != CodeMsg.SUCCESS.getCode()){
            return Result.error(validate);
        }

        //校验该会员信息是否录入
        if (peopleService.isExistMobile(people.getMobile(),0L)){
            return Result.error(CodeMsg.ADMIN_MOBILE_EXIST);
        }

        people.setPassword("123456");

        //计算BMI
        DecimalFormat df=new DecimalFormat("0.0");
        String format = df.format((float)people.getWeight() / ((float)people.getStature()/100 * (float)people.getStature()/100));
        people.setBmi(Double.valueOf(format));

        //计算体脂率
        if (StaticConstants.SEX_UNKONW.equals(people.getSex())){
            people.setBodyFat(0.00);
        }

        if (StaticConstants.SEX_WOMAN.equals(people.getSex())){
            BigDecimal bigDecimalWaistline = new BigDecimal(people.getWaistline());

            BigDecimal bigDecimalWeight = new BigDecimal(people.getWeight());

            //计算参数a
            BigDecimal a = bigDecimalWaistline.multiply(new BigDecimal("0.74"));
            //计算参数b
            BigDecimal b = bigDecimalWeight.multiply(new BigDecimal("0.082")).add(new BigDecimal("34.89"));

            //计算参数体脂
            BigDecimal bodyFat = a.subtract(b).divide(bigDecimalWeight,2,BigDecimal.ROUND_HALF_UP).multiply(new BigDecimal("100"));


            people.setBodyFat(Double.valueOf(String.valueOf(bodyFat)));
        }

        if(StaticConstants.SEX_MAN.equals(people.getSex())){
            BigDecimal bigDecimalWaistline = new BigDecimal(people.getWaistline());

            BigDecimal bigDecimalWeight = new BigDecimal(people.getWeight());

            //计算参数a
            BigDecimal a = bigDecimalWaistline.multiply(new BigDecimal("0.74"));
            //计算参数b
            BigDecimal b = bigDecimalWeight.multiply(new BigDecimal("0.082")).add(new BigDecimal("44.74"));

            //计算参数体脂
            BigDecimal bodyFat = a.subtract(b).divide(bigDecimalWeight,2,BigDecimal.ROUND_HALF_UP).multiply(new BigDecimal("100"));

            people.setBodyFat(Double.valueOf(String.valueOf(bodyFat)));
        }

        //一切符合进行保存
         if (peopleService.save(people) == null) {
             return Result.error(CodeMsg.ADMIN_PEOPLE_ADD_ERROR);
        }

        //保存完成进行日志记录
        operaterLogService.add("添加健身会员，健身会员id：" + people.getId());

        return Result.success(true);
    }

    /**
     * 进入编辑页面
     * @param model
     * @param id
     * @return
     */
    @RequestMapping(value = "/edit",method = RequestMethod.GET)
    public String edit(Model model,Long id){
        model.addAttribute("people",peopleService.find(id));
        return "admin/people/edit";
    }

    /**
     * 表单验证进行编辑
     * @param people
     * @return
     */
    @ResponseBody
    @RequestMapping(value = "/edit",method = RequestMethod.POST)
    public Result<Boolean> edit(People people){
        //进行实体校验
        CodeMsg validate = ValidateEntityUtil.validate(people);
        if (validate.getCode() != CodeMsg.SUCCESS.getCode()){
            return Result.error(validate);
        }

        //校验该会员信息是否录入
        if (peopleService.isExistMobile(people.getMobile(),people.getId())){
            return Result.error(CodeMsg.ADMIN_MOBILE_EXIST);
        }

        //计算体脂率
        if (StaticConstants.SEX_UNKONW.equals(people.getSex())){
            people.setBodyFat(0.00);
        }

        if (StaticConstants.SEX_WOMAN.equals(people.getSex())){
            BigDecimal bigDecimalWaistline = new BigDecimal(people.getWaistline());

            BigDecimal bigDecimalWeight = new BigDecimal(people.getWeight());

            //计算参数a
            BigDecimal a = bigDecimalWaistline.multiply(new BigDecimal("0.74"));
            //计算参数b
            BigDecimal b = bigDecimalWeight.multiply(new BigDecimal("0.082")).add(new BigDecimal("34.89"));

            //计算参数体脂
            BigDecimal bodyFat = a.subtract(b).divide(bigDecimalWeight,2,BigDecimal.ROUND_HALF_UP).multiply(new BigDecimal("100"));


            people.setBodyFat(Double.valueOf(String.valueOf(bodyFat)));
        }

        if(StaticConstants.SEX_MAN.equals(people.getSex())){
            BigDecimal bigDecimalWaistline = new BigDecimal(people.getWaistline());

            BigDecimal bigDecimalWeight = new BigDecimal(people.getWeight());

            //计算参数a
            BigDecimal a = bigDecimalWaistline.multiply(new BigDecimal("0.74"));
            //计算参数b
            BigDecimal b = bigDecimalWeight.multiply(new BigDecimal("0.082")).add(new BigDecimal("44.74"));

            //计算参数体脂
            BigDecimal bodyFat = a.subtract(b).divide(bigDecimalWeight,2,BigDecimal.ROUND_HALF_UP).multiply(new BigDecimal("100"));

            people.setBodyFat(Double.valueOf(String.valueOf(bodyFat)));
        }


        //计算BMI
        DecimalFormat df=new DecimalFormat("0.0");
        String format = df.format((float)people.getWeight() / ((float)people.getStature()/100 * (float)people.getStature()/100));
        people.setBmi(Double.valueOf(format));;


        People people1 = peopleService.find(people.getId());
        people.setPassword(people1.getPassword());
        people.setMemberExpirationTime(people1.getMemberExpirationTime());

        //一切符合进行编辑
        if (peopleService.save(people) == null){
            return Result.error(CodeMsg.ADMIN_PEOPLE_EDIT_ERROR);
        }

        //保存完成进行日志记录
        operaterLogService.add("编辑健身会员，健身会员id：" + people.getId());
        return Result.success(true);
    }

    /**
     * 根据id删除
     * @param id
     * @return
     */
    @ResponseBody
    @RequestMapping(value = "/delete",method = RequestMethod.POST)
    public Result<Boolean> delete(Long id){
        try {
            peopleService.delete(id);
        }catch (Exception e){
            return Result.error(CodeMsg.ADMIN_PEOPLE_DELETE_ERROR);
        }
        operaterLogService.add("删除健身会员，健身会员id：" +id);
        return Result.success(true);
    }


    /**
     * 进入查看会员计划页面
     * @param model
     * @return
     */
    @RequestMapping("/plan")
    public String plan(@RequestParam("id") Long id,Model model){
        model.addAttribute("plans",planService.findAllByPeopleIdOrderByCreateTimeDesc(id));
        return "admin/people/planList";
    }

}
