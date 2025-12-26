package com.xiem.iorc.service;

import java.util.List;
import java.util.Map;

import com.xiem.iorc.domain.Comment;
import org.apache.ibatis.annotations.Param;

/**
 * 评论Service接口
 *
 * @author xiem
 * @date 2025-11-26
 */
public interface ICommentService
{
    /**
     * 查询评论
     *
     * @param commentId 评论主键
     * @return 评论
     */
    public Comment selectCommentByCommentId(String commentId);

    /**
     * 查询评论列表
     *
     * @param comment 评论
     * @return 评论集合
     */
    public List<Comment> selectCommentList(Comment comment);

    /**
     * 新增评论
     *
     * @param comment 评论
     * @return 结果
     */
    public int insertComment(Comment comment);

    /**
     * 批量新增评论
     *
     * @param comments 评论List
     * @return 结果
     */
    public int batchInsertComment(List<Comment> comments);

    /**
     * 修改评论
     *
     * @param comment 评论
     * @return 结果
     */
    public int updateComment(Comment comment);

    /**
     * 批量删除评论
     *
     * @param commentIds 需要删除的评论主键集合
     * @return 结果
     */
    public int deleteCommentByCommentIds(String[] commentIds);

    /**
     * 删除评论信息
     *
     * @param commentId 评论主键
     * @return 结果
     */
    public int deleteCommentByCommentId(String commentId);

    /**
     * 批量查询评论数
     */
    Map<String, Integer> batchSelectCommentCount(List<String> commentIds);

    /**
     * 根据博客ID获取评论列表
     */
    List<Comment> selectCommentByBlogId(@Param("blogId") String blogId);
}
