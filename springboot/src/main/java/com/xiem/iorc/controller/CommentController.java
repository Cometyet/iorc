package com.xiem.iorc.controller;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

import jakarta.servlet.http.HttpServletResponse;
import com.xiem.system.general.utils.SensitiveWordUtil;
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
import com.xiem.iorc.domain.Comment;
import com.xiem.iorc.service.ICommentService;
import com.xiem.system.general.utils.poi.ExcelUtil;
import com.xiem.system.general.core.page.TableDataInfo;

/**
 * 评论Controller
 *
 * @author xiem
 * @date 2025-11-26
 */
@RestController
@RequestMapping("/iorc/comment")
public class CommentController extends BaseController {
    @Autowired
    private ICommentService commentService;

    /**
     * 查询评论列表
     */
    @GetMapping("/list")
    public TableDataInfo list(Comment comment) {
        startPage();
        List<Comment> list = commentService.selectCommentList(comment);
        return getDataTable(list);
    }

    /**
     * 导出评论列表
     */
    @PostMapping("/export")
    public void export(HttpServletResponse response, Comment comment) {
        List<Comment> list = commentService.selectCommentList(comment);
        ExcelUtil<Comment> util = new ExcelUtil<Comment>(Comment. class);
        util.exportExcel(response, list, "评论数据");
    }

    /**
     * 下载模板
     */
    @PostMapping("/importTemplate")
    public void importTemplate(HttpServletResponse response) {
        ExcelUtil<Comment> util = new ExcelUtil<Comment>(Comment. class);
        util.importTemplateExcel(response, "评论数据");
    }

    /**
     * 导入数据
     */
    @PostMapping("/importData")
    public AjaxResult importData(MultipartFile file) throws Exception {
        ExcelUtil<Comment> util = new ExcelUtil<Comment>(Comment. class);
        InputStream inputStream = file.getInputStream();
        List<Comment> list = util.importExcel(inputStream);
        inputStream.close();
        int count = commentService.batchInsertComment(list);
        return AjaxResult.success("导入成功" + count + "条信息！");
    }

    /**
     * 获取评论详细信息
     */
    @GetMapping(value = "/{commentId}")
    public AjaxResult getInfo(@PathVariable("commentId") String commentId) {
        return success(commentService.selectCommentByCommentId(commentId));
    }

    /**
     * 新增评论
     */
    @PostMapping
    public AjaxResult add(@RequestBody Comment comment) {
        int rows = commentService.insertComment(comment);
        if (rows > 0 && "1".equals(comment.getStatus())) {
            Map<String, Object> data = new HashMap<>();
            Set<String> words = SensitiveWordUtil.getSensitiveWordSet(comment.getContent());
            data.put("words", words);
            data.put("contentHighlight", SensitiveWordUtil.highlightSensitiveWord(comment.getContent(), "【", "】"));
            data.put("status", comment.getStatus());
            return AjaxResult.warn("评论内容疑似包含敏感词，已进入人工审核，审核通过后展示", data);
        }
        return toAjax(rows);
    }

    /**
     * 修改评论状态 (审核/屏蔽/下架)
     */
    @PutMapping("/changeStatus")
    public AjaxResult changeStatus(@RequestBody Comment comment) {
        Comment updateComment = new Comment();
        updateComment.setCommentId(comment.getCommentId());
        updateComment.setStatus(comment.getStatus());
        return toAjax(commentService.updateComment(updateComment));
    }

    /**
     * 修改评论
     */
    @PutMapping
    public AjaxResult edit(@RequestBody Comment comment) {
        int rows = commentService.updateComment(comment);
        if (rows > 0 && "1".equals(comment.getStatus())) {
            Map<String, Object> data = new HashMap<>();
            Set<String> words = SensitiveWordUtil.getSensitiveWordSet(comment.getContent());
            data.put("words", words);
            data.put("contentHighlight", SensitiveWordUtil.highlightSensitiveWord(comment.getContent(), "【", "】"));
            data.put("status", comment.getStatus());
            return AjaxResult.warn("评论内容疑似包含敏感词，已进入人工审核，审核通过后展示", data);
        }
        return toAjax(rows);
    }

    /**
     * 删除评论
     */
    @DeleteMapping("/{commentIds}")
    public AjaxResult remove(@PathVariable String[] commentIds) {
        return toAjax(commentService.deleteCommentByCommentIds(commentIds));
    }

    /**
     * 根据博客ID获取评论列表
     */
    @GetMapping("/selectCommentByBlogId/{blogId}")
    public AjaxResult selectCommentByBlogId(@PathVariable("blogId") String blogId) {
        List<Comment> list = commentService.selectCommentByBlogId(blogId);
        return success(list);
    }
}
