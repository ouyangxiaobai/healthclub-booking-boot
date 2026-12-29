package com.yuanlrc.base.controller.admin;

import com.yuanlrc.base.bean.CodeMsg;
import com.yuanlrc.base.bean.PageBean;
import com.yuanlrc.base.bean.Result;
import com.yuanlrc.base.entity.admin.Instrument;
import com.yuanlrc.base.service.admin.InstrumentService;
import com.yuanlrc.base.util.ValidateEntityUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

@Controller
@RequestMapping("/admin/instrument")
public class InstrumentController {

    @Autowired
    private InstrumentService instrumentService;

    /**
     * 进入list页面
     * @param pageBean
     * @param instrument
     * @param model
     * @return
     */
    @RequestMapping("/list")
    public String list(PageBean<Instrument> pageBean, Instrument instrument, Model model){
        model.addAttribute("title","健身器材列表");
        model.addAttribute("pageBean",instrumentService.findAllByName(pageBean,instrument));
        model.addAttribute("name",instrument.getName());
        return "admin/instrument/list";
    }

    /**
     * 进入保存页面
     * @return
     */
    @RequestMapping(value = "/add",method = RequestMethod.GET)
    public String add(){
        return "admin/instrument/add";
    }

    /**
     * 表单验证并保存
     * @param instrument
     * @return
     */
    @ResponseBody
    @RequestMapping(value = "/add",method = RequestMethod.POST)
    public Result<Boolean> add(Instrument instrument){
        //进行实体验证
        CodeMsg validate = ValidateEntityUtil.validate(instrument);
        if (validate.getCode() != CodeMsg.SUCCESS.getCode()){
            return Result.error(validate);
        }

        if (instrumentService.isExistName(instrument.getName(),0L)){
            return Result.error(CodeMsg.ADMIN_INSTRUMENT_NAME_ISE_ERROR);
        }

        if (null == instrumentService.save(instrument)){
            return Result.error(CodeMsg.ADMIN_INSTRUMENT_ADD_ERROR);
        }
        return Result.success(true);
    }

    /**
     * 进入编辑页面
     * @return
     */
    @RequestMapping(value = "/edit",method = RequestMethod.GET)
    public String edit(Model model,Long id){
        model.addAttribute("instrument",instrumentService.find(id));
        return "admin/instrument/edit";
    }

    /**
     * 表单验证并编辑
     * @param instrument
     * @return
     */
    @ResponseBody
    @RequestMapping(value = "/edit",method = RequestMethod.POST)
    public Result<Boolean> edit(Instrument instrument){
        //进行实体验证
        CodeMsg validate = ValidateEntityUtil.validate(instrument);
        if (validate.getCode() != CodeMsg.SUCCESS.getCode()){
            return Result.error(validate);
        }

        if (instrumentService.isExistName(instrument.getName(),instrument.getId())){
            return Result.error(CodeMsg.ADMIN_INSTRUMENT_NAME_ISE_ERROR);
        }

        if (null == instrumentService.save(instrument)){
            return Result.error(CodeMsg.ADMIN_INSTRUMENT_EDIT_ERROR);
        }
        return Result.success(true);
    }

    /**
     * 根据id删除
     * @param id
     * @return
     */
    @ResponseBody
    @RequestMapping(value = "/delete",method = RequestMethod.POST)
    public Result<Boolean> deleteById(@RequestParam("id")Long id){
        try {
            instrumentService.deleteById(id);
        }catch (Exception e){
            return Result.error(CodeMsg.ADMIN_INSTRUMENT_DELETE_ERROR);
        }
        return Result.success(true);
    }




}
