package com.lz.manage.mapper;

import java.util.List;
import com.lz.manage.model.domain.TeamMembers;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;

/**
 * 队员Mapper接口
 * 
 * @author ruoyi
 * @date 2025-12-17
 */
public interface TeamMembersMapper extends BaseMapper<TeamMembers>
{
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
     * 删除队员
     * 
     * @param id 队员主键
     * @return 结果
     */
    public int deleteTeamMembersById(Long id);

    /**
     * 批量删除队员
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteTeamMembersByIds(Long[] ids);
}
