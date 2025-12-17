package com.lz.manage.mapper;

import java.util.List;
import com.lz.manage.model.domain.Goal;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;

/**
 * 目标Mapper接口
 * 
 * @author ruoyi
 * @date 2025-12-17
 */
public interface GoalMapper extends BaseMapper<Goal>
{
    /**
     * 查询目标
     * 
     * @param id 目标主键
     * @return 目标
     */
    public Goal selectGoalById(Long id);

    /**
     * 查询目标列表
     * 
     * @param goal 目标
     * @return 目标集合
     */
    public List<Goal> selectGoalList(Goal goal);

    /**
     * 新增目标
     * 
     * @param goal 目标
     * @return 结果
     */
    public int insertGoal(Goal goal);

    /**
     * 修改目标
     * 
     * @param goal 目标
     * @return 结果
     */
    public int updateGoal(Goal goal);

    /**
     * 删除目标
     * 
     * @param id 目标主键
     * @return 结果
     */
    public int deleteGoalById(Long id);

    /**
     * 批量删除目标
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteGoalByIds(Long[] ids);
}
