package com.lz.manage.model.dto.teamMembers;

import com.lz.manage.model.domain.TeamMembers;
import lombok.Data;
import org.springframework.beans.BeanUtils;

import java.io.Serializable;

/**
 * 队员Vo对象 tb_team_members
 *
 * @author ruoyi
 * @date 2025-12-19
 */
@Data
public class TeamMembersEdit implements Serializable {
    private static final long serialVersionUID = 1L;

    /**
     * 队员编号
     */
    private Long id;

    /**
     * 队伍编号
     */
    private Long teamId;

    /**
     * 用户编号
     */
    private Long userId;

    /**
     * 备注
     */
    private String remark;

    /**
     * 对象转封装类
     *
     * @param teamMembersEdit 编辑对象
     * @return TeamMembers
     */
    public static TeamMembers editToObj(TeamMembersEdit teamMembersEdit) {
        if (teamMembersEdit == null) {
            return null;
        }
        TeamMembers teamMembers = new TeamMembers();
        BeanUtils.copyProperties(teamMembersEdit, teamMembers);
        return teamMembers;
    }
}
