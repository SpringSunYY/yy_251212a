package com.lz.manage.service;

import java.util.List;
import com.lz.manage.model.domain.Synchronous;
import com.lz.manage.model.vo.synchronous.SynchronousVo;
import com.lz.manage.model.dto.synchronous.SynchronousQuery;

import com.baomidou.mybatisplus.extension.service.IService;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
/**
 * 同步信息Service接口
 * 
 * @author ruoyi
 * @date 2025-12-21
 */
public interface ISynchronousService extends IService<Synchronous>
{
    //region mybatis代码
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
     * 批量删除同步信息
     * 
     * @param ids 需要删除的同步信息主键集合
     * @return 结果
     */
    public int deleteSynchronousByIds(Long[] ids);

    /**
     * 删除同步信息信息
     * 
     * @param id 同步信息主键
     * @return 结果
     */
    public int deleteSynchronousById(Long id);
    //endregion
    /**
     * 获取查询条件
     *
     * @param synchronousQuery 查询条件对象
     * @return 查询条件
     */
    QueryWrapper<Synchronous> getQueryWrapper(SynchronousQuery synchronousQuery);

    /**
     * 转换vo
     *
     * @param synchronousList Synchronous集合
     * @return SynchronousVO集合
     */
    List<SynchronousVo> convertVoList(List<Synchronous> synchronousList);

    /**
     * 导入同步信息数据
     *
     * @param synchronousList 同步信息数据列表
     * @param isUpdateSupport 是否更新支持，如果已存在，则进行更新数据
     * @param operName 操作用户
     * @return 结果
     */
    public String importSynchronousData(List<Synchronous> synchronousList, Boolean isUpdateSupport, String operName);
}
