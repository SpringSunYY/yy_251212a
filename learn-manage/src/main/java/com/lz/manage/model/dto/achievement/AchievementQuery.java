package com.lz.manage.model.dto.achievement;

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
import com.lz.manage.model.domain.Achievement;
/**
 * 成就定义Query对象 tb_achievement
 *
 * @author YY
 * @date 2025-12-17
 */
@Data
public class AchievementQuery implements Serializable
{
    private static final long serialVersionUID = 1L;

    /** 成就编号 */
    private Long id;

    /** 成就名称 */
    private String title;

    /** 创建时间 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    private Date createTime;

    /** 更新时间 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    private Date updateTime;

    /** 请求参数 */
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    @TableField(exist = false)
    private Map<String, Object> params;

    /**
     * 对象转封装类
     *
     * @param achievementQuery 查询对象
     * @return Achievement
     */
    public static Achievement queryToObj(AchievementQuery achievementQuery) {
        if (achievementQuery == null) {
            return null;
        }
        Achievement achievement = new Achievement();
        BeanUtils.copyProperties(achievementQuery, achievement);
        return achievement;
    }
}
