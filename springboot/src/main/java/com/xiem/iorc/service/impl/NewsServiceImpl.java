package com.xiem.iorc.service.impl;

import java.util.List;
import com.xiem.system.general.utils.DateUtils;
import com.xiem.system.general.utils.uuid.IdUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.xiem.iorc.mapper.NewsMapper;
import com.xiem.iorc.domain.News;
import com.xiem.iorc.service.INewsService;
import org.apache.ibatis.session.ExecutorType;
import org.apache.ibatis.session.SqlSession;
import org.apache.ibatis.session.SqlSessionFactory;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.CollectionUtils;

/**
 * 红色动态Service业务层处理
 *
 * @author Xiem
 * @date 2025-11-12
 */
@Service
public class NewsServiceImpl implements INewsService
{
    @Autowired
    private NewsMapper newsMapper;

    @Autowired
    private SqlSessionFactory sqlSessionFactory;

    /**
     * 查询红色动态
     *
     * @param newsId 红色动态主键
     * @return 红色动态
     */
    @Override
    public News selectNewsByNewsId(String newsId)
    {
        return newsMapper.selectNewsByNewsId(newsId);
    }

    /**
     * 查询红色动态列表
     *
     * @param news 红色动态
     * @return 红色动态
     */
    @Override
    public List<News> selectNewsList(News news)
    {
        return newsMapper.selectNewsList(news);
    }

    /**
     * 新增红色动态
     *
     * @param news 红色动态
     * @return 结果
     */
    @Override
    public int insertNews(News news)
    {
        news.setCreateTime(DateUtils.getNowDate());
        //生成一个新的UUID，并插入红色动态对象中
        news.setNewsId(IdUtils.fastSimpleUUID());
        return newsMapper.insertNews(news);
    }

    /**
     * 批量新增红色动态
     *
     * @param newss 红色动态List
     * @return 结果
     */
    @Override
    public int batchInsertNews(List<News> newss)
    {
        SqlSession sqlSession = sqlSessionFactory.openSession(ExecutorType.BATCH, false);
        int count = 0;
        if (!CollectionUtils.isEmpty(newss)) {
            try {
                for (int i = 0; i < newss.size(); i++) {
                    int row = newsMapper.insertNews(newss.get(i));
                    // 防止内存溢出，每100次提交一次,并清除缓存
                    boolean bool = (i >0 && i%100 == 0) || i == newss.size() - 1;
                    if (bool){
                        sqlSession.commit();
                        sqlSession.clearCache();
                    }
                    count = i + 1;
                }
            }catch (Exception e){
                e.printStackTrace();
                // 没有提交的数据可以回滚
                sqlSession.rollback();
            }finally {
                sqlSession.close();
                return count;
            }
        }
        return count;
    }

    /**
     * 修改红色动态
     *
     * @param news 红色动态
     * @return 结果
     */
    @Override
    public int updateNews(News news)
    {
        return newsMapper.updateNews(news);
    }

    /**
     * 批量删除红色动态
     *
     * @param newsIds 需要删除的红色动态主键
     * @return 结果
     */
    @Override
    public int deleteNewsByNewsIds(String[] newsIds)
    {
        return newsMapper.deleteNewsByNewsIds(newsIds);
    }

    /**
     * 删除红色动态信息
     *
     * @param newsId 红色动态主键
     * @return 结果
     */
    @Override
    public int deleteNewsByNewsId(String newsId)
    {
        return newsMapper.deleteNewsByNewsId(newsId);
    }

    /**
     * 设置为焦点新闻
     * @param newsId
     * @return
     */
    @Override
    @Transactional
    public int setAsFocusNews(String newsId) {
        //查询红色动态表中是否已存在焦点新闻
        Boolean isFocus = newsMapper.selectIsFocus();
        //如果之前已经存在焦点新闻则将之前的焦点新闻改为非焦点, 如果不存在, 直接跳过
        if (isFocus) {
            //查询红色动态表中此前的焦点新闻的新闻ID
            String oldFocusNewsId = newsMapper.selectOldFocusNewsToId();
            //将之前的焦点新闻改为非焦点
            News news = new News();
            news.setNewsId(oldFocusNewsId);
            news.setIsFocus(false);
            newsMapper.updateNews(news);
        }
        //创建一个红色动态对象
        News news = new News();
        news.setNewsId(newsId);
        news.setIsFocus(true);
        return newsMapper.updateNews(news);
    }

    /**
     * 查询焦点新闻信息
     * @return
     */
    @Override
    public News selectFocusNews() {
        return newsMapper.selectFocusNews();
    }

    /**
     * 查询非焦点新闻列表, 并根据发布时间倒序排序
     * @return
     */
    @Override
    public List<News> selectNonFocusNewsList() {
        return newsMapper.selectNonFocusNewsList();
    }
}
