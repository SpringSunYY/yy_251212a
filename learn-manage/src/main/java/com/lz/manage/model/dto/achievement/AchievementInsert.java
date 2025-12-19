package com.lz.manage.model.dto.achievement;

import com.lz.manage.model.domain.Achievement;
import lombok.Data;
import org.springframework.beans.BeanUtils;

import java.io.Serializable;

/**
 * 成就定义Vo对象 tb_achievement
 *
 * @author YY
 * @date 2025-12-17
 */
@Data
public class AchievementInsert implements Serializable {
    private static final long serialVersionUID = 1L;


    /**
     * 成就名称
     */
    private String title;

    /**
     * 描述
     */
    private String description;

    /**
     * 对象转封装类
     *
     * @param achievementInsert 插入对象
     * @return AchievementInsert
     */
    public static Achievement insertToObj(AchievementInsert achievementInsert) {
        if (achievementInsert == null) {
            return null;
        }
        Achievement achievement = new Achievement();
        BeanUtils.copyProperties(achievementInsert, achievement);
        return achievement;
    }
}
