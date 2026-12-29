package com.yuanlrc.base.controller.home;

import com.yuanlrc.base.entity.admin.People;
import com.yuanlrc.base.entity.admin.Staff;
import com.yuanlrc.base.service.admin.*;
import com.yuanlrc.base.util.SessionUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/home/index")
public class HomeIndexController {

    @Autowired
    private EncyclopediaService encyclopediaService;

    @Autowired
    private ItemService itemService;

    @Autowired
    private StaffService staffService;

    @Autowired
    private InstrumentService instrumentService;

    @Autowired
    private ActivityService activityService;

    @Autowired
    private CoupleBackService coupleBackService;

    @Autowired
    private GymInfoService gymInfoService;

    @Autowired
    private PlanService planService;





    /**
     * 进入首页页面
     * @param model
     * @return
     */
    @RequestMapping("/index")
    public String index(Model model){
        model.addAttribute("activitys",activityService.findAll());
        model.addAttribute("items",itemService.findTop6By(0));
        model.addAttribute("staffs",staffService.findTop5ByType(Staff.COACH));
        model.addAttribute("encyclopedias",encyclopediaService.selTop6CreateTimeDesc());
        model.addAttribute("gymInfo",gymInfoService.findAll());
        return "home/index/index";
    }

    /**
     * 进入项目页面
     * @param model
     * @return
     */
    @RequestMapping("/itemList")
    public String itemList(Model model) {
        model.addAttribute("activitys",activityService.findAll());
        model.addAttribute("items",itemService.findAllByMoneyNull());
        model.addAttribute("gymInfo",gymInfoService.findAll());
        return "home/index/item_list";
    }

    /**
     * 进入器材页面
     * @param model
     * @return
     */
    @RequestMapping("/instrumentList")
    public String instrumentList(Model model){
        model.addAttribute("activitys",activityService.findAll());
        model.addAttribute("gymInfo",gymInfoService.findAll());
        model.addAttribute("instruments",instrumentService.findAll());
        return "home/index/instrument_list";
    }


    /**
     * 进入项目页面
     * @param model
     * @return
     */
    @RequestMapping("/privateItemList")
    public String privateItemList(Model model) {
        model.addAttribute("activitys",activityService.findAll());
        model.addAttribute("items",itemService.findAllByMoneyNotNull());
        model.addAttribute("gymInfo",gymInfoService.findAll());
        return "/home/index/privateItemList";
    }


    /**
     * 进入教练页面
     * @param model
     * @return
     */
    @RequestMapping("/coachList")
    public String coachList(Model model) {
        model.addAttribute("staffs",staffService.findAll());
        model.addAttribute("coachs",staffService.findByType(Staff.COACH));
        model.addAttribute("gymInfo",gymInfoService.findAll());
        return "home/index/coach_list";
    }




    /**
     * 进入百科页面
     * @param model
     * @return
     */
    @RequestMapping("/encyclopediaList")
    public String encyclopediaList(Model model) {
        model.addAttribute("activitys",activityService.findAll());
        model.addAttribute("encyclopedias",encyclopediaService.findAll());
        model.addAttribute("gymInfo",gymInfoService.findAll());
        return "home/index/encyclopedia_list";
    }

    /**
     * 进入留言页面
     * @param model
     * @return
     */
    @RequestMapping("/coupleBackList")
    public String coupleBackList(Model model) {
        model.addAttribute("coupleBacks",coupleBackService.findAll());
        return "home/index/couple_back_list";
    }

    /**
     * 进入首页页面
     * @param model
     * @return
     */
    @RequestMapping("/plan")
    public String plan(Model model){
        People homePeople = SessionUtil.getHomePeople();
        model.addAttribute("plans",planService.findAllByPeopleIdOrderByCreateTimeDesc(homePeople.getId()));
        return "home/index/plan";
    }
}
