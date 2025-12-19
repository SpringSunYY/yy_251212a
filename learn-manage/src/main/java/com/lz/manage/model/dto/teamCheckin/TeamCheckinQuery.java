package com.lz.manage.model.dto.teamCheckin;

import com.baomidou.mybatisplus.annotation.TableField;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.lz.manage.model.domain.TeamCheckin;
import lombok.Data;
import org.springframework.beans.BeanUtils;

import java.io.Serializable;
import java.util.Date;
import java.util.Map;

/**
 * 组队打卡Query对象 tb_team_checkin
 *
 * @author ruoyi
 * @date 2025-12-17
 */
@Data
public class TeamCheckinQuery implements Serializable {
    private static final long serialVersionUID = 1L;

    /**
     * 打卡编号
     */
    private Long id;

    /**
     * 标题
     */
    private String title;

    /**
     * 队伍编号
     */
    private Long teamId;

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
     * 请求参数
     */
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    @TableField(exist = false)
    private Map<String, Object> params;

    /**
     * 对象转封装类
     *
     * @param teamCheckinQuery 查询对象
     * @return TeamCheckin
     */
    public static TeamCheckin queryToObj(TeamCheckinQuery teamCheckinQuery) {
        if (teamCheckinQuery == null) {
            return null;
        }
        TeamCheckin teamCheckin = new TeamCheckin();
        BeanUtils.copyProperties(teamCheckinQuery, teamCheckin);
        return teamCheckin;
    }
}
