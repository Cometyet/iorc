package com.xiem.iorc.mapper;

import java.util.List;
import org.apache.ibatis.annotations.Mapper;
import com.xiem.iorc.domain.Bloglike;
import org.apache.ibatis.annotations.Param;

/**
 * 博客点赞Mapper接口
 *
 * @author xiem
 * @date 2025-11-26
 */
@Mapper
public interface BloglikeMapper {
    /**
     * 查询博客点赞
     *
     * @param bloglikeId 博客点赞主键
     * @return 博客点赞
     */
    public Bloglike selectBloglikeByBloglikeId(String bloglikeId);

    /**
     * 查询博客点赞列表
     *
     * @param bloglike 博客点赞
     * @return 博客点赞集合
     */
    public List<Bloglike> selectBloglikeList(Bloglike bloglike);

    /**
     * 新增博客点赞
     *
     * @param bloglike 博客点赞
     * @return 结果
     */
    public int insertBloglike(Bloglike bloglike);

    /**
     * 修改博客点赞
     *
     * @param bloglike 博客点赞
     * @return 结果
     */
    public int updateBloglike(Bloglike bloglike);

    /**
     * 删除博客点赞
     *
     * @param bloglikeId 博客点赞主键
     * @return 结果
     */
    public int deleteBloglikeByBloglikeId(String bloglikeId);

    /**
     * 批量删除博客点赞
     *
     * @param bloglikeIds 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteBloglikeByBloglikeIds(String[] bloglikeIds);

    /**
     * 判断当前用户有没有对某个博客点过赞
     * @param blogId
     * @param userId
     * @return
     */
    int selectBlogLikeByUserIdAndBlogId(@Param("blogId") String blogId, @Param("userId") Integer userId);

    /**
     * 根据userId和blogId删除博客点赞
     * @param userId
     * @param blogId
     * @return
     */
    int deleteBlogLikeByBlogIdAndUserId(@Param("userId") Integer userId, @Param("blogId") String blogId);
}
