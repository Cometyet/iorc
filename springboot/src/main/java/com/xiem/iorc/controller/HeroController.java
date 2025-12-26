package com.xiem.iorc.controller;

import java.util.List;

import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.xiem.system.general.core.controller.BaseController;
import com.xiem.system.general.core.domain.AjaxResult;

import java.io.InputStream;

import org.springframework.web.multipart.MultipartFile;
import com.xiem.iorc.domain.Hero;
import com.xiem.iorc.service.IHeroService;
import com.xiem.system.general.utils.poi.ExcelUtil;
import com.xiem.system.general.core.page.TableDataInfo;

/**
 * 英雄Controller
 *
 * @author Xiem
 * @date 2025-11-13
 */
@RestController
@RequestMapping("/iorc/hero")
public class HeroController extends BaseController {
    @Autowired
    private IHeroService heroService;

    /**
     * 查询英雄列表
     */
    @GetMapping("/list")
    public TableDataInfo list(Hero hero) {
        startPage();
        List<Hero> list = heroService.selectHeroList(hero);
        return getDataTable(list);
    }

    /**
     * 导出英雄列表
     */
    @PostMapping("/export")
    public void export(HttpServletResponse response, Hero hero) {
        List<Hero> list = heroService.selectHeroList(hero);
        ExcelUtil<Hero> util = new ExcelUtil<Hero>(Hero. class);
        util.exportExcel(response, list, "英雄数据");
    }

    /**
     * 下载模板
     */
    @PostMapping("/importTemplate")
    public void importTemplate(HttpServletResponse response) {
        ExcelUtil<Hero> util = new ExcelUtil<Hero>(Hero. class);
        util.importTemplateExcel(response, "英雄数据");
    }

    /**
     * 导入数据
     */
    @PostMapping("/importData")
    public AjaxResult importData(MultipartFile file) throws Exception {
        ExcelUtil<Hero> util = new ExcelUtil<Hero>(Hero. class);
        InputStream inputStream = file.getInputStream();
        List<Hero> list = util.importExcel(inputStream);
        inputStream.close();
        int count = heroService.batchInsertHero(list);
        return AjaxResult.success("导入成功" + count + "条信息！");
    }

    /**
     * 获取英雄详细信息
     */
    @GetMapping(value = "/{heroId}")
    public AjaxResult getInfo(@PathVariable("heroId") String heroId) {
        return success(heroService.selectHeroByHeroId(heroId));
    }

    /**
     * 新增英雄
     */
    @PostMapping
    public AjaxResult add(@RequestBody Hero hero) {
        return toAjax(heroService.insertHero(hero));
    }

    /**
     * 修改英雄
     */
    @PutMapping
    public AjaxResult edit(@RequestBody Hero hero) {
        return toAjax(heroService.updateHero(hero));
    }

    /**
     * 删除英雄
     */
    @DeleteMapping("/{heroIds}")
    public AjaxResult remove(@PathVariable String[] heroIds) {
        return toAjax(heroService.deleteHeroByHeroIds(heroIds));
    }
}
