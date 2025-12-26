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
import com.xiem.iorc.domain.News;
import com.xiem.iorc.service.INewsService;
import com.xiem.system.general.utils.poi.ExcelUtil;
import com.xiem.system.general.core.page.TableDataInfo;

/**
 * 红色动态Controller
 *
 * @author Xiem
 * @date 2025-11-12
 */
@RestController
@RequestMapping("/iorc/news")
public class NewsController extends BaseController {
    @Autowired
    private INewsService newsService;

    /**
     * 查询红色动态列表
     */
    @GetMapping("/list")
    public TableDataInfo list(News news) {
        startPage();
        List<News> list = newsService.selectNewsList(news);
        return getDataTable(list);
    }

    /**
     * 导出红色动态列表
     */
    @PostMapping("/export")
    public void export(HttpServletResponse response, News news) {
        List<News> list = newsService.selectNewsList(news);
        ExcelUtil<News> util = new ExcelUtil<News>(News. class);
        util.exportExcel(response, list, "红色动态数据");
    }

    /**
     * 下载模板
     */
    @PostMapping("/importTemplate")
    public void importTemplate(HttpServletResponse response) {
        ExcelUtil<News> util = new ExcelUtil<News>(News. class);
        util.importTemplateExcel(response, "红色动态数据");
    }

    /**
     * 导入数据
     */
    @PostMapping("/importData")
    public AjaxResult importData(MultipartFile file) throws Exception {
        ExcelUtil<News> util = new ExcelUtil<News>(News. class);
        InputStream inputStream = file.getInputStream();
        List<News> list = util.importExcel(inputStream);
        inputStream.close();
        int count = newsService.batchInsertNews(list);
        return AjaxResult.success("导入成功" + count + "条信息！");
    }

    /**
     * 获取红色动态详细信息
     */
    @GetMapping(value = "/{newsId}")
    public AjaxResult getInfo(@PathVariable("newsId") String newsId) {
        return success(newsService.selectNewsByNewsId(newsId));
    }

    /**
     * 新增红色动态
     */
    @PostMapping
    public AjaxResult add(@RequestBody News news) {
        return toAjax(newsService.insertNews(news));
    }

    /**
     * 修改红色动态
     */
    @PutMapping
    public AjaxResult edit(@RequestBody News news) {
        return toAjax(newsService.updateNews(news));
    }

    /**
     * 删除红色动态
     */
    @DeleteMapping("/{newsIds}")
    public AjaxResult remove(@PathVariable String[] newsIds) {
        return toAjax(newsService.deleteNewsByNewsIds(newsIds));
    }

    /**
     * 设置为焦点新闻
     */
    @PutMapping("/setAsFocusNews/{newsId}")
    public AjaxResult setAsFocusNews(@PathVariable String newsId) {
        return toAjax(newsService.setAsFocusNews(newsId));
    }

    /**
     * 查询焦点新闻信息
     */
    @GetMapping("/selectFocusNews")
    public AjaxResult selectFocusNews() {
        return success(newsService.selectFocusNews());
    }

    /**
     * 查询非焦点新闻列表, 并根据发布时间倒序排序
     */
    @GetMapping("/selectNonFocusNewsList")
    public AjaxResult selectNonFocusNewsList() {
        return success(newsService.selectNonFocusNewsList());
    }
}
