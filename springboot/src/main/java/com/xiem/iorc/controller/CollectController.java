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
import com.xiem.iorc.domain.Collect;
import com.xiem.iorc.service.ICollectService;
import com.xiem.system.general.utils.poi.ExcelUtil;
import com.xiem.system.general.core.page.TableDataInfo;

/**
 * 博客收藏Controller
 *
 * @author xiem
 * @date 2025-11-26
 */
@RestController
@RequestMapping("/iorc/collect")
public class CollectController extends BaseController {
    @Autowired
    private ICollectService collectService;


    /**
     * 查询博客收藏列表
     */
    @GetMapping("/list")
    public TableDataInfo list(Collect collect) {
        startPage();
        List<Collect> list = collectService.selectCollectList(collect);
        return getDataTable(list);
    }

    /**
     * 导出博客收藏列表
     */
    @PostMapping("/export")
    public void export(HttpServletResponse response, Collect collect) {
        List<Collect> list = collectService.selectCollectList(collect);
        ExcelUtil<Collect> util = new ExcelUtil<Collect>(Collect. class);
        util.exportExcel(response, list, "博客收藏数据");
    }

    /**
     * 下载模板
     */
    @PostMapping("/importTemplate")
    public void importTemplate(HttpServletResponse response) {
        ExcelUtil<Collect> util = new ExcelUtil<Collect>(Collect. class);
        util.importTemplateExcel(response, "博客收藏数据");
    }

    /**
     * 导入数据
     */
    @PostMapping("/importData")
    public AjaxResult importData(MultipartFile file) throws Exception {
        ExcelUtil<Collect> util = new ExcelUtil<Collect>(Collect. class);
        InputStream inputStream = file.getInputStream();
        List<Collect> list = util.importExcel(inputStream);
        inputStream.close();
        int count = collectService.batchInsertCollect(list);
        return AjaxResult.success("导入成功" + count + "条信息！");
    }

    /**
     * 获取博客收藏详细信息
     */
    @GetMapping(value = "/{collectId}")
    public AjaxResult getInfo(@PathVariable("collectId") String collectId) {
        return success(collectService.selectCollectByCollectId(collectId));
    }

    /**
     * 新增博客收藏
     */
    @PostMapping
    public AjaxResult add(@RequestBody Collect collect) {
        return toAjax(collectService.insertCollect(collect));
    }

    /**
     * 修改博客收藏
     */
    @PutMapping
    public AjaxResult edit(@RequestBody Collect collect) {
        return toAjax(collectService.updateCollect(collect));
    }

    /**
     * 删除博客收藏
     */
    @DeleteMapping("/{collectIds}")
    public AjaxResult remove(@PathVariable String[] collectIds) {
        return toAjax(collectService.deleteCollectByCollectIds(collectIds));
    }




}
