package com.xiem.iorc.service;

import java.util.List;
import com.xiem.iorc.domain.Resources;
import com.xiem.iorc.domain.vo.PieVO;

/**
 * 红色资源Service接口
 *
 * @author Xiem
 * @date 2025-11-12
 */
public interface IResourcesService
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
     * 批量新增红色资源
     *
     * @param resourcess 红色资源List
     * @return 结果
     */
    public int batchInsertResources(List<Resources> resourcess);

    /**
     * 修改红色资源
     *
     * @param resources 红色资源
     * @return 结果
     */
    public int updateResources(Resources resources);

    /**
     * 批量删除红色资源
     *
     * @param resourcesIds 需要删除的红色资源主键集合
     * @return 结果
     */
    public int deleteResourcesByResourcesIds(String[] resourcesIds);

    /**
     * 删除红色资源信息
     *
     * @param resourcesId 红色资源主键
     * @return 结果
     */
    public int deleteResourcesByResourcesId(String resourcesId);

    /**
     * 提取唯一分类字段并返回给前端
     * @return
     */
    List<String> selectOnlyCategories();

    /**
     * 查询每种项目分类各有多少个
     * @return
     */
    List<PieVO> selectCategoryChart();
}
