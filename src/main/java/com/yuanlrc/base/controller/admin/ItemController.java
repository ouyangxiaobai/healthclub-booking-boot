package com.yuanlrc.base.controller.admin;

import com.yuanlrc.base.bean.CodeMsg;
import com.yuanlrc.base.bean.PageBean;
import com.yuanlrc.base.bean.Result;
import com.yuanlrc.base.entity.admin.Item;
import com.yuanlrc.base.entity.admin.ItemReserve;
import com.yuanlrc.base.entity.admin.Staff;
import com.yuanlrc.base.entity.admin.User;
import com.yuanlrc.base.service.admin.ItemReserveService;
import com.yuanlrc.base.service.admin.ItemService;
import com.yuanlrc.base.service.admin.StaffService;
import com.yuanlrc.base.util.SessionUtil;
import com.yuanlrc.base.util.ValidateEntityUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/admin/item")
public class ItemController {

    @Autowired
    private ItemService itemService;

    @Autowired
    private ItemReserveService itemReserveService;

    @Autowired
    private StaffService staffService;

    /**
     * 进入list页面
     * @param pageBean
     * @param item
     * @param model
     * @return
     */
    @RequestMapping("/list")
    public String list(PageBean<Item> pageBean, Item item, Model model){
        model.addAttribute("pageBean",itemService.findAllByName(pageBean,item));
        model.addAttribute("title","健身项目列表");
        model.addAttribute("name",item.getName());
        return "admin/item/list";
    }


    /**
     * 进入list页面
     * @param pageBean
     * @param item
     * @param model
     * @return
     */
    @RequestMapping("/listPrivate")
    public String listPrivate(PageBean<Item> pageBean, Item item, Model model){
        model.addAttribute("pageBean",itemService.findAllByNameSpecification(pageBean,item));
        model.addAttribute("title","私教项目列表");
        model.addAttribute("name",item.getName());
        return "admin/item/listPrivate";
    }


    /**
     * 根据项目id查询今天预定人员
     * @param itemId
     * @return
     */
    @RequestMapping("/selCountByItemIdAndNow")
    @ResponseBody
    public Result<List<ItemReserve>> selCountByItemIdAndNow(@RequestParam("itemId")Long itemId){
        return Result.success(itemReserveService.selByItemIdAndNow(itemId));
    }


    /**
     * 进入保存页面
     * @return
     */
    @RequestMapping(value = "/add",method = RequestMethod.GET)
    public String add(){
        return "admin/item/add";
    }

    /**
     * 进入保存页面
     * @return
     */
    @RequestMapping(value = "/addPrivate",method = RequestMethod.GET)
    public String addPrivate(){
        return "admin/item/add_private";
    }

    /**
     * 进行表单验证并保存
     * @param item
     * @return
     */
    @RequestMapping(value = "/add",method = RequestMethod.POST)
    @ResponseBody
    public Result<Boolean> add(Item item){
        User loginedUser = SessionUtil.getLoginedUser();
        Staff byUserId = staffService.findByUserId(loginedUser.getId());
        item.setStaff(byUserId);
        //进行实体验证
        CodeMsg validate = ValidateEntityUtil.validate(item);
        if (validate.getCode() != CodeMsg.SUCCESS.getCode()){
            return Result.error(validate);
        }
        if (item.getMoney() == null){
            item.setMoney(0);
        }

        //判断是否项目名称重复
        if (itemService.isExistName(item.getName(),0L)){
            return Result.error(CodeMsg.ADMIN_ITEM_NAME_ISE_ERROR);
        }

        //实体验证成功进行保存
        if (null == itemService.save(item)){
            return Result.error(CodeMsg.ADMIN_ITEM_ADD_ERROR);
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
        model.addAttribute("item",itemService.find(id));
        return "admin/item/edit";
    }

    /**
     * 进入编辑页面
     * @param model
     * @param id
     * @return
     */
    @RequestMapping(value = "/editPrivate",method = RequestMethod.GET)
    public String editPrivate(Model model,Long id){
        model.addAttribute("item",itemService.find(id));
        return "admin/item/edit_private";
    }

    /**
     * 进行表单验证并编辑
     * @param item
     * @return
     */
    @RequestMapping(value = "/edit",method = RequestMethod.POST)
    @ResponseBody
    public Result<Boolean> edit(Item item){
        //进行实体验证
        CodeMsg validate = ValidateEntityUtil.validate(item);
        if (validate.getCode() != CodeMsg.SUCCESS.getCode()){
            return Result.error(validate);
        }

        Item item1 = itemService.find(item.getId());

        if (item1.getMoney() != 0){
            item.setMoney(item1.getMoney());
        }

        if(item.getMoney() == null){
            item.setMoney(0);
        }

        //判断是否项目名称重复
        if (itemService.isExistName(item.getName(),item.getId())){
            return Result.error(CodeMsg.ADMIN_ITEM_NAME_ISE_ERROR);
        }

        //实体验证成功进行编辑
        if (null == itemService.save(item)){
            return Result.error(CodeMsg.ADMIN_ITEM_EDIT_ERROR);
        }

        return Result.success(true);
    }

    /**
     * 根据id删除
     * @param id
     * @return
     */
    @ResponseBody
    @PostMapping("/delete")
    public Result<Boolean> delete(@RequestParam("id") Long id){
        try {
            List<ItemReserve> itemReserveList = itemReserveService.findByItemId(id);
            if (itemReserveList != null && !itemReserveList.isEmpty()){
                itemReserveService.deleteList(itemReserveList);
            }
            itemService.deleteById(id);
        }catch (Exception e){
            return Result.error(CodeMsg.ADMIN_ITEM_DELETE_ERROR);
        }
        return Result.success(true);
    }

}
