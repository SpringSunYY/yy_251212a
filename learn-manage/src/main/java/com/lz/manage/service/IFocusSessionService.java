package com.lz.manage.service;

import java.util.List;
import com.lz.manage.model.domain.FocusSession;
import com.lz.manage.model.statistics.vo.StatisticsVo;
import com.lz.manage.model.vo.focusSession.FocusSessionVo;
import com.lz.manage.model.dto.focusSession.FocusSessionQuery;

import com.baomidou.mybatisplus.extension.service.IService;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
/**
 * 专注记录Service接口
 *
 * @author ruoyi
 * @date 2025-12-17
 */
public interface IFocusSessionService extends IService<FocusSession>
{
    //region mybatis代码
    /**
     * 查询专注记录
     *
     * @param id 专注记录主键
     * @return 专注记录
     */
    public FocusSession selectFocusSessionById(Long id);

    /**
     * 查询专注记录列表
     *
     * @param focusSession 专注记录
     * @return 专注记录集合
     */
    public List<FocusSession> selectFocusSessionList(FocusSession focusSession);

    /**
     * 新增专注记录
     *
     * @param focusSession 专注记录
     * @return 结果
     */
    public int insertFocusSession(FocusSession focusSession);

    /**
     * 修改专注记录
     *
     * @param focusSession 专注记录
     * @return 结果
     */
    public int updateFocusSession(FocusSession focusSession);

    /**
     * 批量删除专注记录
     *
     * @param ids 需要删除的专注记录主键集合
     * @return 结果
     */
    public int deleteFocusSessionByIds(Long[] ids);

    /**
     * 删除专注记录信息
     *
     * @param id 专注记录主键
     * @return 结果
     */
    public int deleteFocusSessionById(Long id);
    //endregion
    /**
     * 获取查询条件
     *
     * @param focusSessionQuery 查询条件对象
     * @return 查询条件
     */
    QueryWrapper<FocusSession> getQueryWrapper(FocusSessionQuery focusSessionQuery);

    /**
     * 转换vo
     *
     * @param focusSessionList FocusSession集合
     * @return FocusSessionVO集合
     */
    List<FocusSessionVo> convertVoList(List<FocusSession> focusSessionList);

    /**
     * 导入专注记录数据
     *
     * @param focusSessionList 专注记录数据列表
     * @param isUpdateSupport 是否更新支持，如果已存在，则进行更新数据
     * @param operName 操作用户
     * @return 结果
     */
    public String importFocusSessionData(List<FocusSession> focusSessionList, Boolean isUpdateSupport, String operName);

    /**
     * 统计
     * @return
     */
    StatisticsVo statistics();
}
