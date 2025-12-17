package com.lz.manage.model.dto.teamCheckin;

import java.io.Serializable;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;
import org.springframework.beans.BeanUtils;
import com.lz.manage.model.domain.TeamCheckin;
/**
 * 组队打卡Vo对象 tb_team_checkin
 *
 * @author ruoyi
 * @date 2025-12-17
 */
@Data
public class TeamCheckinInsert implements Serializable
{
    private static final long serialVersionUID = 1L;

    /** 队伍编号 */
    private Long teamId;

    /** 用户编号 */
    private Long userId;

    /** 标题 */
    private String title;

    /** 描述 */
    private String content;

    /** 打卡日期 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    private Date checkinDate;

    /**
     * 对象转封装类
     *
     * @param teamCheckinInsert 插入对象
     * @return TeamCheckinInsert
     */
    public static TeamCheckin insertToObj(TeamCheckinInsert teamCheckinInsert) {
        if (teamCheckinInsert == null) {
            return null;
        }
        TeamCheckin teamCheckin = new TeamCheckin();
        BeanUtils.copyProperties(teamCheckinInsert, teamCheckin);
        return teamCheckin;
    }
}
