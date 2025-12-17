package com.lz.manage.service;

import java.util.List;
import com.lz.manage.model.domain.TeamCheckin;
import com.lz.manage.model.vo.teamCheckin.TeamCheckinVo;
import com.lz.manage.model.dto.teamCheckin.TeamCheckinQuery;

import com.baomidou.mybatisplus.extension.service.IService;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
/**
 * 组队打卡Service接口
 * 
 * @author ruoyi
 * @date 2025-12-17
 */
public interface ITeamCheckinService extends IService<TeamCheckin>
{
    //region mybatis代码
    /**
     * 查询组队打卡
     * 
     * @param id 组队打卡主键
     * @return 组队打卡
     */
    public TeamCheckin selectTeamCheckinById(Long id);

    /**
     * 查询组队打卡列表
     * 
     * @param teamCheckin 组队打卡
     * @return 组队打卡集合
     */
    public List<TeamCheckin> selectTeamCheckinList(TeamCheckin teamCheckin);

    /**
     * 新增组队打卡
     * 
     * @param teamCheckin 组队打卡
     * @return 结果
     */
    public int insertTeamCheckin(TeamCheckin teamCheckin);

    /**
     * 修改组队打卡
     * 
     * @param teamCheckin 组队打卡
     * @return 结果
     */
    public int updateTeamCheckin(TeamCheckin teamCheckin);

    /**
     * 批量删除组队打卡
     * 
     * @param ids 需要删除的组队打卡主键集合
     * @return 结果
     */
    public int deleteTeamCheckinByIds(Long[] ids);

    /**
     * 删除组队打卡信息
     * 
     * @param id 组队打卡主键
     * @return 结果
     */
    public int deleteTeamCheckinById(Long id);
    //endregion
    /**
     * 获取查询条件
     *
     * @param teamCheckinQuery 查询条件对象
     * @return 查询条件
     */
    QueryWrapper<TeamCheckin> getQueryWrapper(TeamCheckinQuery teamCheckinQuery);

    /**
     * 转换vo
     *
     * @param teamCheckinList TeamCheckin集合
     * @return TeamCheckinVO集合
     */
    List<TeamCheckinVo> convertVoList(List<TeamCheckin> teamCheckinList);

    /**
     * 导入组队打卡数据
     *
     * @param teamCheckinList 组队打卡数据列表
     * @param isUpdateSupport 是否更新支持，如果已存在，则进行更新数据
     * @param operName 操作用户
     * @return 结果
     */
    public String importTeamCheckinData(List<TeamCheckin> teamCheckinList, Boolean isUpdateSupport, String operName);
}
