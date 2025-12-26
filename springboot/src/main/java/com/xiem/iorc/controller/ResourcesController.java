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
import com.xiem.iorc.domain.Resources;
import com.xiem.iorc.service.IResourcesService;
import com.xiem.system.general.utils.poi.ExcelUtil;
import com.xiem.system.general.core.page.TableDataInfo;

/**
 * 红色资源Controller
 *
 * @author Xiem
 * @date 2025-11-12
 */
@RestController
@RequestMapping("/iorc/resources")
public class ResourcesController extends BaseController {
    @Autowired
    private IResourcesService resourcesService;

    /**
     * 查询红色资源列表
     */
    @GetMapping("/list")
    public TableDataInfo list(Resources resources) {
        startPage();
        List<Resources> list = resourcesService.selectResourcesList(resources);
        return getDataTable(list);
    }

    /**
     * 导出红色资源列表
     */
    @PostMapping("/export")
    public void export(HttpServletResponse response, Resources resources) {
        List<Resources> list = resourcesService.selectResourcesList(resources);
        ExcelUtil<Resources> util = new ExcelUtil<Resources>(Resources. class);
        util.exportExcel(response, list, "红色资源数据");
    }

    /**
     * 下载模板
     */
    @PostMapping("/importTemplate")
    public void importTemplate(HttpServletResponse response) {
        ExcelUtil<Resources> util = new ExcelUtil<Resources>(Resources. class);
        util.importTemplateExcel(response, "红色资源数据");
    }

    /**
     * 导入数据
     */
    @PostMapping("/importData")
    public AjaxResult importData(MultipartFile file) throws Exception {
        ExcelUtil<Resources> util = new ExcelUtil<Resources>(Resources. class);
        InputStream inputStream = file.getInputStream();
        List<Resources> list = util.importExcel(inputStream);
        inputStream.close();
        int count = resourcesService.batchInsertResources(list);
        return AjaxResult.success("导入成功" + count + "条信息！");
    }

    /**
     * 获取红色资源详细信息
     */
    @GetMapping(value = "/{resourcesId}")
    public AjaxResult getInfo(@PathVariable("resourcesId") String resourcesId) {
        return success(resourcesService.selectResourcesByResourcesId(resourcesId));
    }

    /**
     * 新增红色资源
     */
    @PostMapping
    public AjaxResult add(@RequestBody Resources resources) {
        return toAjax(resourcesService.insertResources(resources));
    }

    /**
     * 修改红色资源
     */
    @PutMapping
    public AjaxResult edit(@RequestBody Resources resources) {
        return toAjax(resourcesService.updateResources(resources));
    }

    /**
     * 删除红色资源
     */
    @DeleteMapping("/{resourcesIds}")
    public AjaxResult remove(@PathVariable String[] resourcesIds) {
        return toAjax(resourcesService.deleteResourcesByResourcesIds(resourcesIds));
    }

    /**
     * 提取唯一分类字段并返回给前端
     */
    @GetMapping("/selectOnlyCategories")
    public AjaxResult selectOnlyCategories() {
        List<String> categories = resourcesService.selectOnlyCategories();
        return AjaxResult.success(categories);
    }
}
