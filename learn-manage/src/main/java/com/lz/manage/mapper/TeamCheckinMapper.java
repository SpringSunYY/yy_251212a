package com.lz.manage.mapper;

import java.util.List;
import com.lz.manage.model.domain.TeamCheckin;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;

/**
 * 组队打卡Mapper接口
 * 
 * @author ruoyi
 * @date 2025-12-17
 */
public interface TeamCheckinMapper extends BaseMapper<TeamCheckin>
{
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
     * 删除组队打卡
     * 
     * @param id 组队打卡主键
     * @return 结果
     */
    public int deleteTeamCheckinById(Long id);

    /**
     * 批量删除组队打卡
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteTeamCheckinByIds(Long[] ids);
}
