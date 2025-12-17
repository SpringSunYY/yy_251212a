package com.lz.manage.model.dto.teamMembers;

import java.util.Map;
import java.io.Serializable;
import lombok.Data;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonInclude;
import org.springframework.beans.BeanUtils;
import com.baomidou.mybatisplus.annotation.TableField;
import com.lz.manage.model.domain.TeamMembers;
/**
 * 队员Query对象 tb_team_members
 *
 * @author ruoyi
 * @date 2025-12-17
 */
@Data
public class TeamMembersQuery implements Serializable
{
    private static final long serialVersionUID = 1L;

    /** 请求参数 */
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
