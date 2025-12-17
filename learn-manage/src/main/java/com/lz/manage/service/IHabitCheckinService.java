package com.lz.manage.service;

import java.util.List;
import com.lz.manage.model.domain.HabitCheckin;
import com.lz.manage.model.vo.habitCheckin.HabitCheckinVo;
import com.lz.manage.model.dto.habitCheckin.HabitCheckinQuery;

import com.baomidou.mybatisplus.extension.service.IService;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
/**
 * 习惯打卡Service接口
 * 
 * @author ruoyi
 * @date 2025-12-17
 */
public interface IHabitCheckinService extends IService<HabitCheckin>
{
    //region mybatis代码
    /**
     * 查询习惯打卡
     * 
     * @param id 习惯打卡主键
     * @return 习惯打卡
     */
    public HabitCheckin selectHabitCheckinById(Long id);

    /**
     * 查询习惯打卡列表
     * 
     * @param habitCheckin 习惯打卡
     * @return 习惯打卡集合
     */
    public List<HabitCheckin> selectHabitCheckinList(HabitCheckin habitCheckin);

    /**
     * 新增习惯打卡
     * 
     * @param habitCheckin 习惯打卡
     * @return 结果
     */
    public int insertHabitCheckin(HabitCheckin habitCheckin);

    /**
     * 修改习惯打卡
     * 
     * @param habitCheckin 习惯打卡
     * @return 结果
     */
    public int updateHabitCheckin(HabitCheckin habitCheckin);

    /**
     * 批量删除习惯打卡
     * 
     * @param ids 需要删除的习惯打卡主键集合
     * @return 结果
     */
    public int deleteHabitCheckinByIds(Long[] ids);

    /**
     * 删除习惯打卡信息
     * 
     * @param id 习惯打卡主键
     * @return 结果
     */
    public int deleteHabitCheckinById(Long id);
    //endregion
    /**
     * 获取查询条件
     *
     * @param habitCheckinQuery 查询条件对象
     * @return 查询条件
     */
    QueryWrapper<HabitCheckin> getQueryWrapper(HabitCheckinQuery habitCheckinQuery);

    /**
     * 转换vo
     *
     * @param habitCheckinList HabitCheckin集合
     * @return HabitCheckinVO集合
     */
    List<HabitCheckinVo> convertVoList(List<HabitCheckin> habitCheckinList);

    /**
     * 导入习惯打卡数据
     *
     * @param habitCheckinList 习惯打卡数据列表
     * @param isUpdateSupport 是否更新支持，如果已存在，则进行更新数据
     * @param operName 操作用户
     * @return 结果
     */
    public String importHabitCheckinData(List<HabitCheckin> habitCheckinList, Boolean isUpdateSupport, String operName);
}
