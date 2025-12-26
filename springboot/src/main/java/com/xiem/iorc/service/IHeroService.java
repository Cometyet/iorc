package com.xiem.iorc.service;

import java.util.List;
import com.xiem.iorc.domain.Hero;

/**
 * 英雄Service接口
 *
 * @author Xiem
 * @date 2025-11-13
 */
public interface IHeroService
{
    /**
     * 查询英雄
     *
     * @param heroId 英雄主键
     * @return 英雄
     */
    public Hero selectHeroByHeroId(String heroId);

    /**
     * 查询英雄列表
     *
     * @param hero 英雄
     * @return 英雄集合
     */
    public List<Hero> selectHeroList(Hero hero);

    /**
     * 新增英雄
     *
     * @param hero 英雄
     * @return 结果
     */
    public int insertHero(Hero hero);

    /**
     * 批量新增英雄
     *
     * @param heros 英雄List
     * @return 结果
     */
    public int batchInsertHero(List<Hero> heros);

    /**
     * 修改英雄
     *
     * @param hero 英雄
     * @return 结果
     */
    public int updateHero(Hero hero);

    /**
     * 批量删除英雄
     *
     * @param heroIds 需要删除的英雄主键集合
     * @return 结果
     */
    public int deleteHeroByHeroIds(String[] heroIds);

    /**
     * 删除英雄信息
     *
     * @param heroId 英雄主键
     * @return 结果
     */
    public int deleteHeroByHeroId(String heroId);
}
