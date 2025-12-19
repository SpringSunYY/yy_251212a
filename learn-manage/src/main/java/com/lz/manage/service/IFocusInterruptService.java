package com.lz.manage.service;

import java.util.List;
import com.lz.manage.model.domain.FocusInterrupt;
import com.lz.manage.model.statistics.vo.StatisticsVo;
import com.lz.manage.model.vo.focusInterrupt.FocusInterruptVo;
import com.lz.manage.model.dto.focusInterrupt.FocusInterruptQuery;

import com.baomidou.mybatisplus.extension.service.IService;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
/**
 * 干扰屏蔽Service接口
 *
 * @author ruoyi
 * @date 2025-12-17
 */
public interface IFocusInterruptService extends IService<FocusInterrupt>
{
    //region mybatis代码
    /**
     * 查询干扰屏蔽
     *
     * @param id 干扰屏蔽主键
     * @return 干扰屏蔽
     */
    public FocusInterrupt selectFocusInterruptById(Long id);

    /**
     * 查询干扰屏蔽列表
     *
     * @param focusInterrupt 干扰屏蔽
     * @return 干扰屏蔽集合
     */
    public List<FocusInterrupt> selectFocusInterruptList(FocusInterrupt focusInterrupt);

    /**
     * 新增干扰屏蔽
     *
     * @param focusInterrupt 干扰屏蔽
     * @return 结果
     */
    public int insertFocusInterrupt(FocusInterrupt focusInterrupt);

    /**
     * 修改干扰屏蔽
     *
     * @param focusInterrupt 干扰屏蔽
     * @return 结果
     */
    public int updateFocusInterrupt(FocusInterrupt focusInterrupt);

    /**
     * 批量删除干扰屏蔽
     *
     * @param ids 需要删除的干扰屏蔽主键集合
     * @return 结果
     */
    public int deleteFocusInterruptByIds(Long[] ids);

    /**
     * 删除干扰屏蔽信息
     *
     * @param id 干扰屏蔽主键
     * @return 结果
     */
    public int deleteFocusInterruptById(Long id);
    //endregion
    /**
     * 获取查询条件
     *
     * @param focusInterruptQuery 查询条件对象
     * @return 查询条件
     */
    QueryWrapper<FocusInterrupt> getQueryWrapper(FocusInterruptQuery focusInterruptQuery);

    /**
     * 转换vo
     *
     * @param focusInterruptList FocusInterrupt集合
     * @return FocusInterruptVO集合
     */
    List<FocusInterruptVo> convertVoList(List<FocusInterrupt> focusInterruptList);

    /**
     * 导入干扰屏蔽数据
     *
     * @param focusInterruptList 干扰屏蔽数据列表
     * @param isUpdateSupport 是否更新支持，如果已存在，则进行更新数据
     * @param operName 操作用户
     * @return 结果
     */
    public String importFocusInterruptData(List<FocusInterrupt> focusInterruptList, Boolean isUpdateSupport, String operName);

    /**
     * 获取统计数据
     *
     * @param userId 用户id
     * @return 统计数据
     */
    StatisticsVo statistics(Long userId);
}
