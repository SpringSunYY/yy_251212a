package com.lz.manage.service;

import java.util.List;
import com.lz.manage.model.domain.Habit;
import com.lz.manage.model.vo.habit.HabitVo;
import com.lz.manage.model.dto.habit.HabitQuery;

import com.baomidou.mybatisplus.extension.service.IService;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
/**
 * 习惯Service接口
 * 
 * @author ruoyi
 * @date 2025-12-17
 */
public interface IHabitService extends IService<Habit>
{
    //region mybatis代码
    /**
     * 查询习惯
     * 
     * @param id 习惯主键
     * @return 习惯
     */
    public Habit selectHabitById(Long id);

    /**
     * 查询习惯列表
     * 
     * @param habit 习惯
     * @return 习惯集合
     */
    public List<Habit> selectHabitList(Habit habit);

    /**
     * 新增习惯
     * 
     * @param habit 习惯
     * @return 结果
     */
    public int insertHabit(Habit habit);

    /**
     * 修改习惯
     * 
     * @param habit 习惯
     * @return 结果
     */
    public int updateHabit(Habit habit);

    /**
     * 批量删除习惯
     * 
     * @param ids 需要删除的习惯主键集合
     * @return 结果
     */
    public int deleteHabitByIds(Long[] ids);

    /**
     * 删除习惯信息
     * 
     * @param id 习惯主键
     * @return 结果
     */
    public int deleteHabitById(Long id);
    //endregion
    /**
     * 获取查询条件
     *
     * @param habitQuery 查询条件对象
     * @return 查询条件
     */
    QueryWrapper<Habit> getQueryWrapper(HabitQuery habitQuery);

    /**
     * 转换vo
     *
     * @param habitList Habit集合
     * @return HabitVO集合
     */
    List<HabitVo> convertVoList(List<Habit> habitList);

    /**
     * 导入习惯数据
     *
     * @param habitList 习惯数据列表
     * @param isUpdateSupport 是否更新支持，如果已存在，则进行更新数据
     * @param operName 操作用户
     * @return 结果
     */
    public String importHabitData(List<Habit> habitList, Boolean isUpdateSupport, String operName);
}
