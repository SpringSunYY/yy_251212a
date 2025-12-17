package com.lz.manage.model.vo.teamMembers;

import java.io.Serializable;
import java.util.Date;
import lombok.Data;
import com.lz.common.annotation.Excel;
import org.springframework.beans.BeanUtils;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.lz.manage.model.domain.TeamMembers;
/**
 * 队员Vo对象 tb_team_members
 *
 * @author ruoyi
 * @date 2025-12-17
 */
@Data
public class TeamMembersVo implements Serializable
{
    private static final long serialVersionUID = 1L;

    /** 队伍编号 */
    private Long teamId;

    /** 用户编号 */
    private Long userId;


     /**
     * 对象转封装类
     *
     * @param teamMembers TeamMembers实体对象
     * @return TeamMembersVo
     */
    public static TeamMembersVo objToVo(TeamMembers teamMembers) {
        if (teamMembers == null) {
            return null;
        }
        TeamMembersVo teamMembersVo = new TeamMembersVo();
        BeanUtils.copyProperties(teamMembers, teamMembersVo);
        return teamMembersVo;
    }
}
