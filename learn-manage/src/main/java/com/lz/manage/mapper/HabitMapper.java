package com.lz.manage.mapper;

import java.util.List;
import com.lz.manage.model.domain.Habit;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;

/**
 * 习惯Mapper接口
 * 
 * @author ruoyi
 * @date 2025-12-17
 */
public interface HabitMapper extends BaseMapper<Habit>
{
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
     * 删除习惯
     * 
     * @param id 习惯主键
     * @return 结果
     */
    public int deleteHabitById(Long id);

    /**
     * 批量删除习惯
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteHabitByIds(Long[] ids);
}
