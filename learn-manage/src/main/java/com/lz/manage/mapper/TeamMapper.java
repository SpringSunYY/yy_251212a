package com.lz.manage.mapper;

import java.util.List;
import com.lz.manage.model.domain.Team;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;

/**
 * 组队Mapper接口
 * 
 * @author ruoyi
 * @date 2025-12-17
 */
public interface TeamMapper extends BaseMapper<Team>
{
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
     * 删除组队
     * 
     * @param id 组队主键
     * @return 结果
     */
    public int deleteTeamById(Long id);

    /**
     * 批量删除组队
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteTeamByIds(Long[] ids);
}
