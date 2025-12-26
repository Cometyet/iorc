package com.xiem.iorc.mapper;

import java.util.List;
import org.apache.ibatis.annotations.Mapper;
import com.xiem.iorc.domain.Blog;

/**
 * 博客Mapper接口
 *
 * @author fast
 * @date 2025-11-23
 */
@Mapper
public interface BlogMapper
{
    /**
     * 查询博客
     *
     * @param blogId 博客主键
     * @return 博客
     */
    public Blog selectBlogByBlogId(String blogId);

    /**
     * 查询博客列表
     *
     * @param blog 博客
     * @return 博客集合
     */
    public List<Blog> selectBlogList(Blog blog);

    /**
     * 查询当前用户自己发布的博客列表
     *
     * @param blog 博客
     * @return 博客集合
     */
    public List<Blog> selectMyBlogList(Blog blog);

    /**
     * 新增博客
     *
     * @param blog 博客
     * @return 结果
     */
    public int insertBlog(Blog blog);

    /**
     * 修改博客
     *
     * @param blog 博客
     * @return 结果
     */
    public int updateBlog(Blog blog);

    /**
     * 删除博客
     *
     * @param blogId 博客主键
     * @return 结果
     */
    public int deleteBlogByBlogId(String blogId);

    /**
     * 批量删除博客
     *
     * @param blogIds 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteBlogByBlogIds(String[] blogIds);
}
