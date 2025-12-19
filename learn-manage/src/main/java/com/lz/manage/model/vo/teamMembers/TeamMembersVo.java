package com.lz.manage.model.vo.teamMembers;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.lz.manage.model.domain.TeamMembers;
import lombok.Data;
import org.springframework.beans.BeanUtils;

import java.io.Serializable;
import java.util.Date;

/**
 * 队员Vo对象 tb_team_members
 *
 * @author ruoyi
 * @date 2025-12-19
 */
@Data
public class TeamMembersVo implements Serializable {
    private static final long serialVersionUID = 1L;

    /**
     * 队员编号
     */
    private Long id;

    /**
     * 队伍编号
     */
    private Long teamId;
    private String teamName;

    /**
     * 用户编号
     */
    private Long userId;
    private String userName;

    /**
     * 备注
     */
    private String remark;

    /**
     * 创建时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd")
    private Date createTime;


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
