package com.yuanlrc.base.controller.admin;

import com.yuanlrc.base.bean.CodeMsg;
import com.yuanlrc.base.bean.PageBean;
import com.yuanlrc.base.bean.Result;
import com.yuanlrc.base.entity.admin.Encyclopedia;
import com.yuanlrc.base.service.admin.EncyclopediaService;
import com.yuanlrc.base.util.ValidateEntityUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import java.util.Map;

@Controller
@RequestMapping("/admin/encyclopedia")
public class EncyclopediaController {

    @Autowired
    private EncyclopediaService encyclopediaService;

    /**
     * 进入list页面
     * @param pageBean
     * @param encyclopedia
     * @param model
     * @return
     */
    @RequestMapping("/list")
    public String list(PageBean<Encyclopedia> pageBean, Encyclopedia encyclopedia, Model model){
        model.addAttribute("getTitle",encyclopedia.getTitle());
        model.addAttribute("pageBean",encyclopediaService.findAllByTitle(pageBean,encyclopedia));
        model.addAttribute("title","健身百科列表(当少于6条记录时请确保条数为复数)");
        return "admin/encyclopedia/list";
    }

    /**
     * 进入保存页面
     * @return
     */
    @RequestMapping(value = "/add",method = RequestMethod.GET)
    public String add(){
        return "admin/encyclopedia/add";
    }

    /**
     * 进行表单验证并保存
     * @param encyclopedia
     * @return
     */
    @RequestMapping(value = "/add",method = RequestMethod.POST)
    @ResponseBody
    public Result<Boolean> add(Encyclopedia encyclopedia){
        //验证实体
        CodeMsg validate = ValidateEntityUtil.validate(encyclopedia);
        if (validate.getCode() != CodeMsg.SUCCESS.getCode()){
            return Result.error(validate);
        }

        //实体验证成功进行保存
        if (null == encyclopediaService.save(encyclopedia)){
            return Result.error(CodeMsg.ADMIN_ENCYCLOPEDIA_ADD_ERROR);
        }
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
        model.addAttribute("encyclopedia",encyclopediaService.find(id));
        return "admin/encyclopedia/edit";
    }

    /**
     * 表单验证并编辑
     * @param encyclopedia
     * @return
     */
    @RequestMapping(value = "/edit",method = RequestMethod.POST)
    @ResponseBody
    public Result<Boolean> edit(Encyclopedia encyclopedia){
        //验证实体
        CodeMsg validate = ValidateEntityUtil.validate(encyclopedia);
        if (validate.getCode() != CodeMsg.SUCCESS.getCode()){
            return Result.error(validate);
        }

        //实体验证成功进行编辑
        if (null == encyclopediaService.save(encyclopedia)){
            return Result.error(CodeMsg.ADMIN_ENCYCLOPEDIA_EDIT_ERROR);
        }
        return Result.success(true);
    }

    /**
     * 根据id删除
     * @param id
     * @return
     */
    @RequestMapping(value = "/delete",method = RequestMethod.POST)
    @ResponseBody
    public Result<Boolean> delete(@RequestParam("id")Long id){
        try {
            encyclopediaService.deleteById(id);
        }catch (Exception e){
            return Result.error(CodeMsg.ADMIN_ENCYCLOPEDIA_DELETE_ERROR);
        }
        return Result.success(true);
    }


}
