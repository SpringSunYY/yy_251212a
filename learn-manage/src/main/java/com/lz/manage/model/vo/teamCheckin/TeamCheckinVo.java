package com.lz.manage.model.vo.teamCheckin;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.lz.manage.model.domain.TeamCheckin;
import lombok.Data;
import org.springframework.beans.BeanUtils;

import java.io.Serializable;
import java.util.Date;

/**
 * 组队打卡Vo对象 tb_team_checkin
 *
 * @author ruoyi
 * @date 2025-12-17
 */
@Data
public class TeamCheckinVo implements Serializable {
    private static final long serialVersionUID = 1L;

    /**
     * 打卡编号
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
     * 标题
     */
    private String title;

    /**
     * 描述
     */
    private String content;

    /**
     * 打卡日期
     */
    @JsonFormat(pattern = "yyyy-MM-dd")
    private Date checkinDate;

    /**
     * 创建时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd")
    private Date createTime;

    /**
     * 更新时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd")
    private Date updateTime;


    /**
     * 对象转封装类
     *
     * @param teamCheckin TeamCheckin实体对象
     * @return TeamCheckinVo
     */
    public static TeamCheckinVo objToVo(TeamCheckin teamCheckin) {
        if (teamCheckin == null) {
            return null;
        }
        TeamCheckinVo teamCheckinVo = new TeamCheckinVo();
        BeanUtils.copyProperties(teamCheckin, teamCheckinVo);
        return teamCheckinVo;
    }
}
