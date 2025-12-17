package com.lz.manage.service;

import java.util.List;
import com.lz.manage.model.domain.Team;
import com.lz.manage.model.vo.team.TeamVo;
import com.lz.manage.model.dto.team.TeamQuery;

import com.baomidou.mybatisplus.extension.service.IService;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
/**
 * 组队Service接口
 * 
 * @author ruoyi
 * @date 2025-12-17
 */
public interface ITeamService extends IService<Team>
{
    //region mybatis代码
    /**
     * 查询组队
     * 
     * @param id 组队主键
     * @return 组队
     */
    public Team selectTeamById(Long id);

    /**
     * 查询组队列表
     * 
     * @param team 组队
     * @return 组队集合
     */
    public List<Team> selectTeamList(Team team);

    /**
     * 新增组队
     * 
     * @param team 组队
     * @return 结果
     */
    public int insertTeam(Team team);

    /**
     * 修改组队
     * 
     * @param team 组队
     * @return 结果
     */
    public int updateTeam(Team team);

    /**
     * 批量删除组队
     * 
     * @param ids 需要删除的组队主键集合
     * @return 结果
     */
    public int deleteTeamByIds(Long[] ids);

    /**
     * 删除组队信息
     * 
     * @param id 组队主键
     * @return 结果
     */
    public int deleteTeamById(Long id);
    //endregion
    /**
     * 获取查询条件
     *
     * @param teamQuery 查询条件对象
     * @return 查询条件
     */
    QueryWrapper<Team> getQueryWrapper(TeamQuery teamQuery);

    /**
     * 转换vo
     *
     * @param teamList Team集合
     * @return TeamVO集合
     */
    List<TeamVo> convertVoList(List<Team> teamList);

    /**
     * 导入组队数据
     *
     * @param teamList 组队数据列表
     * @param isUpdateSupport 是否更新支持，如果已存在，则进行更新数据
     * @param operName 操作用户
     * @return 结果
     */
    public String importTeamData(List<Team> teamList, Boolean isUpdateSupport, String operName);
}
