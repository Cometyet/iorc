package com.xiem.iorc.service;

import java.util.List;
import com.xiem.iorc.domain.News;

/**
 * 红色动态Service接口
 *
 * @author Xiem
 * @date 2025-11-12
 */
public interface INewsService
{
    /**
     * 查询红色动态
     *
     * @param newsId 红色动态主键
     * @return 红色动态
     */
    public News selectNewsByNewsId(String newsId);

    /**
     * 查询红色动态列表
     *
     * @param news 红色动态
     * @return 红色动态集合
     */
    public List<News> selectNewsList(News news);

    /**
     * 新增红色动态
     *
     * @param news 红色动态
     * @return 结果
     */
    public int insertNews(News news);

    /**
     * 批量新增红色动态
     *
     * @param newss 红色动态List
     * @return 结果
     */
    public int batchInsertNews(List<News> newss);

    /**
     * 修改红色动态
     *
     * @param news 红色动态
     * @return 结果
     */
    public int updateNews(News news);

    /**
     * 批量删除红色动态
     *
     * @param newsIds 需要删除的红色动态主键集合
     * @return 结果
     */
    public int deleteNewsByNewsIds(String[] newsIds);

    /**
     * 删除红色动态信息
     *
     * @param newsId 红色动态主键
     * @return 结果
     */
    public int deleteNewsByNewsId(String newsId);

    /**
     * 设置为焦点新闻
     * @param newsId
     * @return
     */
    int setAsFocusNews(String newsId);

    /**
     * 查询焦点新闻信息
     * @return
     */
    News selectFocusNews();

    /**
     * 查询非焦点新闻列表, 并根据发布时间倒序排序
     * @return
     */
    List<News> selectNonFocusNewsList();
}
