package com.lz.manage.service;

import java.util.List;
import com.lz.manage.model.domain.TeamMembers;
import com.lz.manage.model.vo.teamMembers.TeamMembersVo;
import com.lz.manage.model.dto.teamMembers.TeamMembersQuery;

import com.baomidou.mybatisplus.extension.service.IService;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
/**
 * 队员Service接口
 * 
 * @author ruoyi
 * @date 2025-12-17
 */
public interface ITeamMembersService extends IService<TeamMembers>
{
    //region mybatis代码
    /**
     * 查询队员
     * 
     * @param id 队员主键
     * @return 队员
     */
    public TeamMembers selectTeamMembersById(Long id);

    /**
     * 查询队员列表
     * 
     * @param teamMembers 队员
     * @return 队员集合
     */
    public List<TeamMembers> selectTeamMembersList(TeamMembers teamMembers);

    /**
     * 新增队员
     * 
     * @param teamMembers 队员
     * @return 结果
     */
    public int insertTeamMembers(TeamMembers teamMembers);

    /**
     * 修改队员
     * 
     * @param teamMembers 队员
     * @return 结果
     */
    public int updateTeamMembers(TeamMembers teamMembers);

    /**
     * 批量删除队员
     * 
     * @param ids 需要删除的队员主键集合
     * @return 结果
     */
    public int deleteTeamMembersByIds(Long[] ids);

    /**
     * 删除队员信息
     * 
     * @param id 队员主键
     * @return 结果
     */
    public int deleteTeamMembersById(Long id);
    //endregion
    /**
     * 获取查询条件
     *
     * @param teamMembersQuery 查询条件对象
     * @return 查询条件
     */
    QueryWrapper<TeamMembers> getQueryWrapper(TeamMembersQuery teamMembersQuery);

    /**
     * 转换vo
     *
     * @param teamMembersList TeamMembers集合
     * @return TeamMembersVO集合
     */
    List<TeamMembersVo> convertVoList(List<TeamMembers> teamMembersList);

    /**
     * 导入队员数据
     *
     * @param teamMembersList 队员数据列表
     * @param isUpdateSupport 是否更新支持，如果已存在，则进行更新数据
     * @param operName 操作用户
     * @return 结果
     */
    public String importTeamMembersData(List<TeamMembers> teamMembersList, Boolean isUpdateSupport, String operName);
}
