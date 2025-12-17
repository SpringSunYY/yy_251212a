package com.lz.manage.model.dto.userAchievement;

import java.io.Serializable;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;
import org.springframework.beans.BeanUtils;
import com.lz.manage.model.domain.UserAchievement;
/**
 * 用户成就Vo对象 tb_user_achievement
 *
 * @author ruoyi
 * @date 2025-12-17
 */
@Data
public class UserAchievementInsert implements Serializable
{
    private static final long serialVersionUID = 1L;

    /** 用户编号 */
    private Long userId;

    /** 成就编号 */
    private Long achievementId;

    /** 解锁时间 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    private Date unlockTime;

    /**
     * 对象转封装类
     *
     * @param userAchievementInsert 插入对象
     * @return UserAchievementInsert
     */
    public static UserAchievement insertToObj(UserAchievementInsert userAchievementInsert) {
        if (userAchievementInsert == null) {
            return null;
        }
        UserAchievement userAchievement = new UserAchievement();
        BeanUtils.copyProperties(userAchievementInsert, userAchievement);
        return userAchievement;
    }
}
