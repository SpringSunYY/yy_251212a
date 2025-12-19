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
public class TeamMembersInsert implements Serializable {
    private static final long serialVersionUID = 1L;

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
     * @param teamMembersInsert 插入对象
     * @return TeamMembersInsert
     */
    public static TeamMembers insertToObj(TeamMembersInsert teamMembersInsert) {
        if (teamMembersInsert == null) {
            return null;
        }
        TeamMembers teamMembers = new TeamMembers();
        BeanUtils.copyProperties(teamMembersInsert, teamMembers);
        return teamMembers;
    }
}
