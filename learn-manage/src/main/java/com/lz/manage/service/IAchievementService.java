package com.lz.manage.service;

import java.util.List;
import com.lz.manage.model.domain.Achievement;
import com.lz.manage.model.vo.achievement.AchievementVo;
import com.lz.manage.model.dto.achievement.AchievementQuery;

import com.baomidou.mybatisplus.extension.service.IService;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
/**
 * 成就定义Service接口
 * 
 * @author YY
 * @date 2025-12-17
 */
public interface IAchievementService extends IService<Achievement>
{
    //region mybatis代码
    /**
     * 查询成就定义
     * 
     * @param id 成就定义主键
     * @return 成就定义
     */
    public Achievement selectAchievementById(Long id);

    /**
     * 查询成就定义列表
     * 
     * @param achievement 成就定义
     * @return 成就定义集合
     */
    public List<Achievement> selectAchievementList(Achievement achievement);

    /**
     * 新增成就定义
     * 
     * @param achievement 成就定义
     * @return 结果
     */
    public int insertAchievement(Achievement achievement);

    /**
     * 修改成就定义
     * 
     * @param achievement 成就定义
     * @return 结果
     */
    public int updateAchievement(Achievement achievement);

    /**
     * 批量删除成就定义
     * 
     * @param ids 需要删除的成就定义主键集合
     * @return 结果
     */
    public int deleteAchievementByIds(Long[] ids);

    /**
     * 删除成就定义信息
     * 
     * @param id 成就定义主键
     * @return 结果
     */
    public int deleteAchievementById(Long id);
    //endregion
    /**
     * 获取查询条件
     *
     * @param achievementQuery 查询条件对象
     * @return 查询条件
     */
    QueryWrapper<Achievement> getQueryWrapper(AchievementQuery achievementQuery);

    /**
     * 转换vo
     *
     * @param achievementList Achievement集合
     * @return AchievementVO集合
     */
    List<AchievementVo> convertVoList(List<Achievement> achievementList);

    /**
     * 导入成就定义数据
     *
     * @param achievementList 成就定义数据列表
     * @param isUpdateSupport 是否更新支持，如果已存在，则进行更新数据
     * @param operName 操作用户
     * @return 结果
     */
    public String importAchievementData(List<Achievement> achievementList, Boolean isUpdateSupport, String operName);
}
