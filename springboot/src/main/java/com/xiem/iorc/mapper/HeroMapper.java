package com.xiem.iorc.mapper;

import java.util.List;
import org.apache.ibatis.annotations.Mapper;
import com.xiem.iorc.domain.Hero;
import com.xiem.iorc.domain.HeroContribution;

/**
 * 英雄Mapper接口
 *
 * @author Xiem
 * @date 2025-11-13
 */
@Mapper
public interface HeroMapper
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
     * 修改英雄
     *
     * @param hero 英雄
     * @return 结果
     */
    public int updateHero(Hero hero);

    /**
     * 删除英雄
     *
     * @param heroId 英雄主键
     * @return 结果
     */
    public int deleteHeroByHeroId(String heroId);

    /**
     * 批量删除英雄
     *
     * @param heroIds 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteHeroByHeroIds(String[] heroIds);

    /**
     * 批量删除传承贡献
     *
     * @param heroIds 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteHeroContributionByHeroIds(String[] heroIds);

    /**
     * 批量新增传承贡献
     *
     * @param heroContributionList 传承贡献列表
     * @return 结果
     */
    public int batchHeroContribution(List<HeroContribution> heroContributionList);


    /**
     * 通过英雄主键删除传承贡献信息
     *
     * @param heroId 英雄ID
     * @return 结果
     */
    public int deleteHeroContributionByHeroId(String heroId);
}
