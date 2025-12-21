package com.lz.manage.mapper;

import java.util.List;
import com.lz.manage.model.domain.Synchronous;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;

/**
 * 同步信息Mapper接口
 * 
 * @author ruoyi
 * @date 2025-12-21
 */
public interface SynchronousMapper extends BaseMapper<Synchronous>
{
    /**
     * 查询同步信息
     * 
     * @param id 同步信息主键
     * @return 同步信息
     */
    public Synchronous selectSynchronousById(Long id);

    /**
     * 查询同步信息列表
     * 
     * @param synchronous 同步信息
     * @return 同步信息集合
     */
    public List<Synchronous> selectSynchronousList(Synchronous synchronous);

    /**
     * 新增同步信息
     * 
     * @param synchronous 同步信息
     * @return 结果
     */
    public int insertSynchronous(Synchronous synchronous);

    /**
     * 修改同步信息
     * 
     * @param synchronous 同步信息
     * @return 结果
     */
    public int updateSynchronous(Synchronous synchronous);

    /**
     * 删除同步信息
     * 
     * @param id 同步信息主键
     * @return 结果
     */
    public int deleteSynchronousById(Long id);

    /**
     * 批量删除同步信息
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteSynchronousByIds(Long[] ids);
}
