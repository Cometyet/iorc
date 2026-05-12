package com.xiem.iorc.controller;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

import com.xiem.iorc.service.IBloglikeService;
import com.xiem.iorc.service.ICollectService;
import com.xiem.system.general.utils.SensitiveWordUtil;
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
import com.xiem.iorc.domain.Blog;
import com.xiem.iorc.service.IBlogService;
import com.xiem.system.general.utils.poi.ExcelUtil;
import com.xiem.system.general.core.page.TableDataInfo;

/**
 * 博客Controller
 *
 * @author xiem
 * @date 2025-11-23
 */
@RestController
@RequestMapping("/iorc/blog")
public class BlogController extends BaseController {
    @Autowired
    private IBlogService blogService;

    @Autowired
    private IBloglikeService bloglikeService;

    @Autowired
    private ICollectService collectService;

    /**
     * 查询博客列表
     */
    @GetMapping("/list")
    public TableDataInfo list(Blog blog) {
        startPage();
        List<Blog> list = blogService.selectBlogList(blog);
        return getDataTable(list);
    }

    /**
     * 导出博客列表
     */
    @PostMapping("/export")
    public void export(HttpServletResponse response, Blog blog) {
        List<Blog> list = blogService.selectBlogList(blog);
        ExcelUtil<Blog> util = new ExcelUtil<Blog>(Blog. class);
        util.exportExcel(response, list, "博客数据");
    }

    /**
     * 下载模板
     */
    @PostMapping("/importTemplate")
    public void importTemplate(HttpServletResponse response) {
        ExcelUtil<Blog> util = new ExcelUtil<Blog>(Blog. class);
        util.importTemplateExcel(response, "博客数据");
    }

    /**
     * 导入数据
     */
    @PostMapping("/importData")
    public AjaxResult importData(MultipartFile file) throws Exception {
        ExcelUtil<Blog> util = new ExcelUtil<Blog>(Blog. class);
        InputStream inputStream = file.getInputStream();
        List<Blog> list = util.importExcel(inputStream);
        inputStream.close();
        int count = blogService.batchInsertBlog(list);
        return AjaxResult.success("导入成功" + count + "条信息！");
    }

    /**
     * 获取博客详细信息
     */
    @GetMapping(value = "/{blogId}")
    public AjaxResult getInfo(@PathVariable("blogId") String blogId) {
        return success(blogService.selectBlogByBlogId(blogId));
    }

    /**
     * 新增博客
     */
    @PostMapping
    public AjaxResult add(@RequestBody Blog blog) {
        int rows = blogService.insertBlog(blog);
        return handleSensitiveWordCheck(blog, rows);
    }

    /**
     * 修改博客状态 (审核/屏蔽/下架)
     */
    @PutMapping("/changeStatus")
    public AjaxResult changeStatus(@RequestBody Blog blog) {
        Blog updateBlog = new Blog();
        updateBlog.setBlogId(blog.getBlogId());
        updateBlog.setStatus(blog.getStatus());
        return toAjax(blogService.updateBlog(updateBlog));
    }

    /**
     * 修改博客
     */
    @PutMapping
    public AjaxResult edit(@RequestBody Blog blog) {
        int rows = blogService.updateBlog(blog);
        return handleSensitiveWordCheck(blog, rows);
    }

    /**
     * 删除博客
     */
    @DeleteMapping("/{blogIds}")
    public AjaxResult remove(@PathVariable String[] blogIds) {
        return toAjax(blogService.deleteBlogByBlogIds(blogIds));
    }

    /**
     * 判断当前用户有没有对某个博客点过赞
     */
    @GetMapping("/selectBlogLikeByUserIdAndBlogId/{blogId}")
    public AjaxResult selectBlogLikeByUserIdAndBlogId(@PathVariable("blogId") String blogId) {
        int likeByUserIdAndBlogId = bloglikeService.selectBlogLikeByUserIdAndBlogId(blogId);
        if (likeByUserIdAndBlogId > 0) { //点过赞
            return success(true);
        }else { //没有点过赞
            return success(false);
        }
    }

    /**
     * 根据userId和blogId删除博客点赞
     */
    @DeleteMapping("/deleteBlogLikeByBlogIdAndUserId/{blogId}")
    public AjaxResult deleteBlogLikeByBlogIdAndUserId(@PathVariable String blogId) {
        return toAjax(bloglikeService.deleteBlogLikeByBlogIdAndUserId(blogId));
    }

    /**
     * 判断当前用户有没有对某个博客收藏过
     */
    @GetMapping("/selectCollectByUserIdAndBlogId/{blogId}")
    public AjaxResult selectCollectByUserIdAndBlogId(@PathVariable("blogId") String blogId) {
        int collectByUserIdAndBlogId = collectService.selectCollectByUserIdAndBlogId(blogId);
        if (collectByUserIdAndBlogId > 0) { //收藏过
            return success(true);
        }else { //没有收藏过
            return success(false);
        }
    }

    /**
     * 根据userId和blogId删除博客收藏
     */
    @DeleteMapping("/deleteCollectByUserIdAndBlogId/{blogId}")
    public AjaxResult deleteCollectByUserIdAndBlogId(@PathVariable String blogId) {
        return toAjax(collectService.deleteCollectByUserIdAndBlogId(blogId));
    }

    /**
     * 根据用户ID查询博客列表
     */
    @GetMapping("/selectBlogListByUserId")
    public TableDataInfo selectBlogListByUserId(Blog blog) {
        startPage();
        blog.setUserId(getUserId());
        List<Blog> list = blogService.selectBlogList(blog);
        return getDataTable(list);
    }

    /**
     * 查询当前登录用户自己发布的博客列表
     */
    @GetMapping("/selectMyBlogList")
    public TableDataInfo selectMyBlogList(Blog blog) {
        startPage();
        blog.setUserId(getUserId());
        List<Blog> list = blogService.selectMyBlogList(blog);
        return getDataTable(list);
    }

    /**
     * 查询当前登录用户的博客数据
     */
    @GetMapping("/selectBlogDataByUserId")
    public AjaxResult selectBlogDataByUserId() {
        return success(collectService.selectBlogDataByUserId());
    }

    private AjaxResult handleSensitiveWordCheck(Blog blog, int rows) {
        if (rows <= 0) {
            return toAjax(rows);
        }
        if (!"1".equals(blog.getStatus())) {
            return toAjax(rows);
        }
        Map<String, Object> data = new HashMap<>();
        Set<String> titleWords = SensitiveWordUtil.getSensitiveWordSet(blog.getTitle());
        Set<String> contentWords = SensitiveWordUtil.getSensitiveWordSet(blog.getContent());
        List<String> words = new ArrayList<>();
        words.addAll(titleWords);
        words.addAll(contentWords);
        data.put("words", words);
        data.put("titleHighlight", SensitiveWordUtil.highlightSensitiveWord(blog.getTitle(), "【", "】"));
        data.put("contentHighlight", SensitiveWordUtil.highlightSensitiveWord(blog.getContent(), "【", "】"));
        data.put("status", blog.getStatus());
        return AjaxResult.warn("内容疑似包含敏感词，已进入人工审核，审核通过后展示", data);
    }

}
