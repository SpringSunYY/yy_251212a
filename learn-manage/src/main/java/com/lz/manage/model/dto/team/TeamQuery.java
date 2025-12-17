package com.lz.manage.model.dto.team;

import java.util.Map;
import java.io.Serializable;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonInclude;
import org.springframework.beans.BeanUtils;
import com.baomidou.mybatisplus.annotation.TableField;
import com.lz.manage.model.domain.Team;
/**
 * 组队Query对象 tb_team
 *
 * @author ruoyi
 * @date 2025-12-17
 */
@Data
public class TeamQuery implements Serializable
{
    private static final long serialVersionUID = 1L;

    /** 队伍编号 */
    private Long id;

    /** 队伍名称 */
    private String name;

    /** 创建时间 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    private Date createTime;

    /** 请求参数 */
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    @TableField(exist = false)
    private Map<String, Object> params;

    /**
     * 对象转封装类
     *
     * @param teamQuery 查询对象
     * @return Team
     */
    public static Team queryToObj(TeamQuery teamQuery) {
        if (teamQuery == null) {
            return null;
        }
        Team team = new Team();
        BeanUtils.copyProperties(teamQuery, team);
        return team;
    }
}
