package com.lz.manage.service;

import java.util.List;
import com.lz.manage.model.domain.Goal;
import com.lz.manage.model.vo.goal.GoalVo;
import com.lz.manage.model.dto.goal.GoalQuery;

import com.baomidou.mybatisplus.extension.service.IService;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
/**
 * 目标Service接口
 * 
 * @author ruoyi
 * @date 2025-12-17
 */
public interface IGoalService extends IService<Goal>
{
    //region mybatis代码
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
     * 批量删除目标
     * 
     * @param ids 需要删除的目标主键集合
     * @return 结果
     */
    public int deleteGoalByIds(Long[] ids);

    /**
     * 删除目标信息
     * 
     * @param id 目标主键
     * @return 结果
     */
    public int deleteGoalById(Long id);
    //endregion
    /**
     * 获取查询条件
     *
     * @param goalQuery 查询条件对象
     * @return 查询条件
     */
    QueryWrapper<Goal> getQueryWrapper(GoalQuery goalQuery);

    /**
     * 转换vo
     *
     * @param goalList Goal集合
     * @return GoalVO集合
     */
    List<GoalVo> convertVoList(List<Goal> goalList);

    /**
     * 导入目标数据
     *
     * @param goalList 目标数据列表
     * @param isUpdateSupport 是否更新支持，如果已存在，则进行更新数据
     * @param operName 操作用户
     * @return 结果
     */
    public String importGoalData(List<Goal> goalList, Boolean isUpdateSupport, String operName);
}
