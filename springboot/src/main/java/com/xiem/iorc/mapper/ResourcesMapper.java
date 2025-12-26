package com.xiem.iorc.mapper;

import java.util.List;

import com.xiem.iorc.domain.vo.PieVO;
import org.apache.ibatis.annotations.Mapper;
import com.xiem.iorc.domain.Resources;

/**
 * 红色资源Mapper接口
 *
 * @author Xiem
 * @date 2025-11-12
 */
@Mapper
public interface ResourcesMapper
{
    /**
     * 查询红色资源
     *
     * @param resourcesId 红色资源主键
     * @return 红色资源
     */
    public Resources selectResourcesByResourcesId(String resourcesId);

    /**
     * 查询红色资源列表
     *
     * @param resources 红色资源
     * @return 红色资源集合
     */
    public List<Resources> selectResourcesList(Resources resources);

    /**
     * 新增红色资源
     *
     * @param resources 红色资源
     * @return 结果
     */
    public int insertResources(Resources resources);

    /**
     * 修改红色资源
     *
     * @param resources 红色资源
     * @return 结果
     */
    public int updateResources(Resources resources);

    /**
     * 删除红色资源
     *
     * @param resourcesId 红色资源主键
     * @return 结果
     */
    public int deleteResourcesByResourcesId(String resourcesId);

    /**
     * 批量删除红色资源
     *
     * @param resourcesIds 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteResourcesByResourcesIds(String[] resourcesIds);

    List<String> selectOnlyCategories();

    /**
     * 查询每种项目分类各有多少个
     * @return
     */
    List<PieVO> selectCategoryChart();
}
