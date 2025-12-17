package com.lz.manage.mapper;

import java.util.List;
import com.lz.manage.model.domain.Achievement;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;

/**
 * 成就定义Mapper接口
 * 
 * @author YY
 * @date 2025-12-17
 */
public interface AchievementMapper extends BaseMapper<Achievement>
{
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
     * 删除成就定义
     * 
     * @param id 成就定义主键
     * @return 结果
     */
    public int deleteAchievementById(Long id);

    /**
     * 批量删除成就定义
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteAchievementByIds(Long[] ids);
}
