package com.lz.manage.model.dto.team;

import java.io.Serializable;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;
import org.springframework.beans.BeanUtils;
import com.lz.manage.model.domain.Team;
/**
 * 组队Vo对象 tb_team
 *
 * @author ruoyi
 * @date 2025-12-17
 */
@Data
public class TeamEdit implements Serializable
{
    private static final long serialVersionUID = 1L;
    private Long id;
    /** 队伍名称 */
    private String name;

    /** 队长 */
    private Long userId;

    /** 描述 */
    private String content;

    /**
     * 对象转封装类
     *
     * @param teamEdit 编辑对象
     * @return Team
     */
    public static Team editToObj(TeamEdit teamEdit) {
        if (teamEdit == null) {
            return null;
        }
        Team team = new Team();
        BeanUtils.copyProperties(teamEdit, team);
        return team;
    }
}
