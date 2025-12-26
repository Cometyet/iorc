package com.xiem.iorc.service.impl;

import java.util.List;

import com.xiem.iorc.domain.vo.PieVO;
import com.xiem.system.general.utils.DateUtils;
import com.xiem.system.general.utils.uuid.IdUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.xiem.iorc.mapper.ResourcesMapper;
import com.xiem.iorc.domain.Resources;
import com.xiem.iorc.service.IResourcesService;
import org.apache.ibatis.session.ExecutorType;
import org.apache.ibatis.session.SqlSession;
import org.apache.ibatis.session.SqlSessionFactory;
import org.springframework.util.CollectionUtils;

/**
 * 红色资源Service业务层处理
 *
 * @author Xiem
 * @date 2025-11-12
 */
@Service
public class ResourcesServiceImpl implements IResourcesService
{
    @Autowired
    private ResourcesMapper resourcesMapper;

    @Autowired
    private SqlSessionFactory sqlSessionFactory;

    /**
     * 查询红色资源
     *
     * @param resourcesId 红色资源主键
     * @return 红色资源
     */
    @Override
    public Resources selectResourcesByResourcesId(String resourcesId)
    {
        return resourcesMapper.selectResourcesByResourcesId(resourcesId);
    }

    /**
     * 查询红色资源列表
     *
     * @param resources 红色资源
     * @return 红色资源
     */
    @Override
    public List<Resources> selectResourcesList(Resources resources)
    {
        return resourcesMapper.selectResourcesList(resources);
    }

    /**
     * 新增红色资源
     *
     * @param resources 红色资源
     * @return 结果
     */
    @Override
    public int insertResources(Resources resources) {
        resources.setCreateTime(DateUtils.getNowDate());
        //生成一个UUID并插入至红色资源对象中
        resources.setResourcesId(IdUtils.fastSimpleUUID());
        return resourcesMapper.insertResources(resources);
    }

    /**
     * 批量新增红色资源
     *
     * @param resourcess 红色资源List
     * @return 结果
     */
    @Override
    public int batchInsertResources(List<Resources> resourcess)
    {
        SqlSession sqlSession = sqlSessionFactory.openSession(ExecutorType.BATCH, false);
        int count = 0;
        if (!CollectionUtils.isEmpty(resourcess)) {
            try {
                for (int i = 0; i < resourcess.size(); i++) {
                    int row = resourcesMapper.insertResources(resourcess.get(i));
                    // 防止内存溢出，每100次提交一次,并清除缓存
                    boolean bool = (i >0 && i%100 == 0) || i == resourcess.size() - 1;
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
     * 修改红色资源
     *
     * @param resources 红色资源
     * @return 结果
     */
    @Override
    public int updateResources(Resources resources)
    {
        return resourcesMapper.updateResources(resources);
    }

    /**
     * 批量删除红色资源
     *
     * @param resourcesIds 需要删除的红色资源主键
     * @return 结果
     */
    @Override
    public int deleteResourcesByResourcesIds(String[] resourcesIds)
    {
        return resourcesMapper.deleteResourcesByResourcesIds(resourcesIds);
    }

    /**
     * 删除红色资源信息
     *
     * @param resourcesId 红色资源主键
     * @return 结果
     */
    @Override
    public int deleteResourcesByResourcesId(String resourcesId)
    {
        return resourcesMapper.deleteResourcesByResourcesId(resourcesId);
    }
    /**
     * 提取唯一分类字段并返回给前端
     * @return
     */
    @Override
    public List<String> selectOnlyCategories() {
        return resourcesMapper.selectOnlyCategories();
    }

    /**
     * 查询每种项目分类各有多少个
     * @return
     */
    @Override
    public List<PieVO> selectCategoryChart() {
        return resourcesMapper.selectCategoryChart();
    }
}
