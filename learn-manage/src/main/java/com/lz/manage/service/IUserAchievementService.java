package com.lz.manage.service;

import java.util.List;
import com.lz.manage.model.domain.UserAchievement;
import com.lz.manage.model.vo.userAchievement.UserAchievementVo;
import com.lz.manage.model.dto.userAchievement.UserAchievementQuery;

import com.baomidou.mybatisplus.extension.service.IService;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
/**
 * 用户成就Service接口
 * 
 * @author ruoyi
 * @date 2025-12-17
 */
public interface IUserAchievementService extends IService<UserAchievement>
{
    //region mybatis代码
    /**
     * 查询用户成就
     * 
     * @param id 用户成就主键
     * @return 用户成就
     */
    public UserAchievement selectUserAchievementById(Long id);

    /**
     * 查询用户成就列表
     * 
     * @param userAchievement 用户成就
     * @return 用户成就集合
     */
    public List<UserAchievement> selectUserAchievementList(UserAchievement userAchievement);

    /**
     * 新增用户成就
     * 
     * @param userAchievement 用户成就
     * @return 结果
     */
    public int insertUserAchievement(UserAchievement userAchievement);

    /**
     * 修改用户成就
     * 
     * @param userAchievement 用户成就
     * @return 结果
     */
    public int updateUserAchievement(UserAchievement userAchievement);

    /**
     * 批量删除用户成就
     * 
     * @param ids 需要删除的用户成就主键集合
     * @return 结果
     */
    public int deleteUserAchievementByIds(Long[] ids);

    /**
     * 删除用户成就信息
     * 
     * @param id 用户成就主键
     * @return 结果
     */
    public int deleteUserAchievementById(Long id);
    //endregion
    /**
     * 获取查询条件
     *
     * @param userAchievementQuery 查询条件对象
     * @return 查询条件
     */
    QueryWrapper<UserAchievement> getQueryWrapper(UserAchievementQuery userAchievementQuery);

    /**
     * 转换vo
     *
     * @param userAchievementList UserAchievement集合
     * @return UserAchievementVO集合
     */
    List<UserAchievementVo> convertVoList(List<UserAchievement> userAchievementList);

    /**
     * 导入用户成就数据
     *
     * @param userAchievementList 用户成就数据列表
     * @param isUpdateSupport 是否更新支持，如果已存在，则进行更新数据
     * @param operName 操作用户
     * @return 结果
     */
    public String importUserAchievementData(List<UserAchievement> userAchievementList, Boolean isUpdateSupport, String operName);
}
