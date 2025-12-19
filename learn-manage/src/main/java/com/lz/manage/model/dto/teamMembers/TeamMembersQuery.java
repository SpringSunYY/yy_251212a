package com.lz.manage.model.dto.teamMembers;

import com.baomidou.mybatisplus.annotation.TableField;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.lz.manage.model.domain.TeamMembers;
import lombok.Data;
import org.springframework.beans.BeanUtils;

import java.io.Serializable;
import java.util.Map;

/**
 * 队员Query对象 tb_team_members
 *
 * @author ruoyi
 * @date 2025-12-19
 */
@Data
public class TeamMembersQuery implements Serializable {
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
     * 请求参数
     */
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    @TableField(exist = false)
    private Map<String, Object> params;

    /**
     * 对象转封装类
     *
     * @param teamMembersQuery 查询对象
     * @return TeamMembers
     */
    public static TeamMembers queryToObj(TeamMembersQuery teamMembersQuery) {
        if (teamMembersQuery == null) {
            return null;
        }
        TeamMembers teamMembers = new TeamMembers();
        BeanUtils.copyProperties(teamMembersQuery, teamMembers);
        return teamMembers;
    }
}
