package com.lz.manage.model.vo.team;

import java.io.Serializable;
import java.util.Date;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;
import com.lz.common.annotation.Excel;
import org.springframework.beans.BeanUtils;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.lz.manage.model.domain.Team;
/**
 * 组队Vo对象 tb_team
 *
 * @author ruoyi
 * @date 2025-12-17
 */
@Data
public class TeamVo implements Serializable
{
    private static final long serialVersionUID = 1L;

    /** 队伍编号 */
    private Long id;

    /** 队伍名称 */
    private String name;

    /** 队长 */
    private Long userId;

    /** 描述 */
    private String content;

    /** 创建时间 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    private Date createTime;


     /**
     * 对象转封装类
     *
     * @param team Team实体对象
     * @return TeamVo
     */
    public static TeamVo objToVo(Team team) {
        if (team == null) {
            return null;
        }
        TeamVo teamVo = new TeamVo();
        BeanUtils.copyProperties(team, teamVo);
        return teamVo;
    }
}
