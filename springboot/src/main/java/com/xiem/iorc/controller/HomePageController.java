package com.xiem.iorc.controller;

import com.xiem.iorc.domain.Resources;
import com.xiem.iorc.domain.Hero;
import com.xiem.iorc.domain.News;
import com.xiem.iorc.domain.vo.BarVO;
import com.xiem.iorc.domain.vo.HomeCountVo;
import com.xiem.iorc.domain.vo.PieVO;
import com.xiem.iorc.service.IResourcesService;
import com.xiem.iorc.service.IHeroService;
import com.xiem.iorc.service.INewsService;
import com.xiem.system.domain.SysUser;
import com.xiem.system.general.core.controller.BaseController;
import com.xiem.system.general.core.domain.AjaxResult;
import com.xiem.system.service.ISysUserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * 后台首页Controller
 */
@RestController
@RequestMapping("/home/page")
public class HomePageController extends BaseController {
    @Autowired
    private IResourcesService resourcesService;
    @Autowired
    private IHeroService heroService;
    @Autowired
    private INewsService newsService;
    @Autowired
    private ISysUserService userService;

    /**
     * 查询红色资源数 英雄数 红色动态数 用户数
     */
    @GetMapping("/selectHomeCount")
    public AjaxResult selectHomeCount() {
        //红色资源数
        int resourcesCount = resourcesService.selectResourcesList(new Resources()).size();
        //英雄数
        int heroCount = heroService.selectHeroList(new Hero()).size();
        //红色动态数
        int newsCount = newsService.selectNewsList(new News()).size();
        //用户数
        int userCount = userService.selectUserList(new SysUser()).size();

        HomeCountVo homeCountVo = new HomeCountVo();
        homeCountVo.setResourcesCount(resourcesCount);
        homeCountVo.setHeroCount(heroCount);
        homeCountVo.setNewsCount(newsCount);
        homeCountVo.setUserCount(userCount);
        return AjaxResult.success(homeCountVo);
    }

    /**
     * 查询首页柱状图数据
     */
    @GetMapping("/selectBarData")
    public AjaxResult selectBarData() {
        //红色资源数
        int resourcesCount = resourcesService.selectResourcesList(new Resources()).size();
        //英雄数
        int heroCount = heroService.selectHeroList(new Hero()).size();
        //红色动态数
        int newsCount = newsService.selectNewsList(new News()).size();
        //用户数
        int userCount = userService.selectUserList(new SysUser()).size();
        //准备要返回的数组数据
        String[] categories = {"红色资源", "英雄", "红色动态", "用户"};
        Integer[] data = {resourcesCount, heroCount, newsCount, userCount};
        BarVO barVO = new BarVO();
        barVO.setCategories(categories);
        barVO.setData(data);
        return success(barVO);
    }

    /**
     * 查询项目分类统计饼图数据
     */
    @GetMapping("/selectPieData")
    public AjaxResult selectPieData() {
        //查询每种项目分类各有多少个
        List<PieVO> pieVoList = resourcesService.selectCategoryChart();
        return success(pieVoList);
    }

}