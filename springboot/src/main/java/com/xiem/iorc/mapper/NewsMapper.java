package com.xiem.iorc.mapper;

import java.util.List;
import org.apache.ibatis.annotations.Mapper;
import com.xiem.iorc.domain.News;

/**
 * 红色动态Mapper接口
 *
 * @author Xiem
 * @date 2025-11-12
 */
@Mapper
public interface NewsMapper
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
     * 修改红色动态
     *
     * @param news 红色动态
     * @return 结果
     */
    public int updateNews(News news);

    /**
     * 删除红色动态
     *
     * @param newsId 红色动态主键
     * @return 结果
     */
    public int deleteNewsByNewsId(String newsId);

    /**
     * 批量删除红色动态
     *
     * @param newsIds 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteNewsByNewsIds(String[] newsIds);

    /**
     * 查询红色动态表中是否已存在焦点新闻
     * @return
     */
    Boolean selectIsFocus();

    /**
     * 查询红色动态表中此前的焦点新闻的新闻ID
     * @return
     */
    String selectOldFocusNewsToId();

    /**
     * 查询焦点新闻信息
     * @return
     */
    News selectFocusNews();

    List<News> selectNonFocusNewsList();
}
