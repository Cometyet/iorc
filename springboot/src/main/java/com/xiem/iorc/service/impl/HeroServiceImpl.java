package com.xiem.iorc.service.impl;

import java.util.List;

import com.xiem.system.general.utils.uuid.IdUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.ArrayList;
import com.xiem.system.general.utils.StringUtils;
import org.springframework.transaction.annotation.Transactional;
import com.xiem.iorc.domain.HeroContribution;
import com.xiem.iorc.mapper.HeroMapper;
import com.xiem.iorc.domain.Hero;
import com.xiem.iorc.service.IHeroService;
import org.apache.ibatis.session.ExecutorType;
import org.apache.ibatis.session.SqlSession;
import org.apache.ibatis.session.SqlSessionFactory;
import org.springframework.util.CollectionUtils;

/**
 * 英雄Service业务层处理
 *
 * @author Xiem
 * @date 2025-11-13
 */
@Service
public class HeroServiceImpl implements IHeroService
{
    @Autowired
    private HeroMapper heroMapper;

    @Autowired
    private SqlSessionFactory sqlSessionFactory;

    /**
     * 查询英雄
     *
     * @param heroId 英雄主键
     * @return 英雄
     */
    @Override
    public Hero selectHeroByHeroId(String heroId)
    {
        return heroMapper.selectHeroByHeroId(heroId);
    }

    /**
     * 查询英雄列表
     *
     * @param hero 英雄
     * @return 英雄
     */
    @Override
    public List<Hero> selectHeroList(Hero hero)
    {
        return heroMapper.selectHeroList(hero);
    }

    /**
     * 新增英雄
     *
     * @param hero 英雄
     * @return 结果
     */
    @Transactional
    @Override
    public int insertHero(Hero hero)
    {
        hero.setHeroId(IdUtils.fastSimpleUUID());
        int rows = heroMapper.insertHero(hero);
        insertHeroContribution(hero);
        return rows;
    }

    /**
     * 批量新增英雄
     *
     * @param heros 英雄List
     * @return 结果
     */
    @Override
    public int batchInsertHero(List<Hero> heros)
    {
        SqlSession sqlSession = sqlSessionFactory.openSession(ExecutorType.BATCH, false);
        int count = 0;
        if (!CollectionUtils.isEmpty(heros)) {
            try {
                for (int i = 0; i < heros.size(); i++) {
                    int row = heroMapper.insertHero(heros.get(i));
                    // 防止内存溢出，每100次提交一次,并清除缓存
                    boolean bool = (i >0 && i%100 == 0) || i == heros.size() - 1;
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
     * 修改英雄
     *
     * @param hero 英雄
     * @return 结果
     */
    @Transactional
    @Override
    public int updateHero(Hero hero)
    {
        heroMapper.deleteHeroContributionByHeroId(hero.getHeroId());
        insertHeroContribution(hero);
        return heroMapper.updateHero(hero);
    }

    /**
     * 批量删除英雄
     *
     * @param heroIds 需要删除的英雄主键
     * @return 结果
     */
    @Transactional
    @Override
    public int deleteHeroByHeroIds(String[] heroIds)
    {
        heroMapper.deleteHeroContributionByHeroIds(heroIds);
        return heroMapper.deleteHeroByHeroIds(heroIds);
    }

    /**
     * 删除英雄信息
     *
     * @param heroId 英雄主键
     * @return 结果
     */
    @Transactional
    @Override
    public int deleteHeroByHeroId(String heroId)
    {
        heroMapper.deleteHeroContributionByHeroId(heroId);
        return heroMapper.deleteHeroByHeroId(heroId);
    }

    /**
     * 新增传承贡献信息
     *
     * @param hero 英雄对象
     */
    public void insertHeroContribution(Hero hero)
    {
        List<HeroContribution> heroContributionList = hero.getHeroContributionList();
        String heroId = hero.getHeroId();
        if (StringUtils.isNotNull(heroContributionList))
        {
            List<HeroContribution> list = new ArrayList<HeroContribution>();
            for (HeroContribution heroContribution : heroContributionList)
            {
                heroContribution.setHeroId(heroId);
                list.add(heroContribution);
            }
            if (list.size() > 0)
            {
                heroMapper.batchHeroContribution(list);
            }
        }
    }
}
