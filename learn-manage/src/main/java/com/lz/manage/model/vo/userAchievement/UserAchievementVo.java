package com.lz.manage.model.vo.userAchievement;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.lz.manage.model.domain.UserAchievement;
import lombok.Data;
import org.springframework.beans.BeanUtils;

import java.io.Serializable;
import java.util.Date;

/**
 * 用户成就Vo对象 tb_user_achievement
 *
 * @author ruoyi
 * @date 2025-12-17
 */
@Data
public class UserAchievementVo implements Serializable {
    private static final long serialVersionUID = 1L;

    /**
     * 编号
     */
    private Long id;

    /**
     * 用户编号
     */
    private Long userId;
    private String userName;

    /**
     * 成就编号
     */
    private Long achievementId;
    private String achievementName;

    /**
     * 解锁时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd")
    private Date unlockTime;


    /**
     * 对象转封装类
     *
     * @param userAchievement UserAchievement实体对象
     * @return UserAchievementVo
     */
    public static UserAchievementVo objToVo(UserAchievement userAchievement) {
        if (userAchievement == null) {
            return null;
        }
        UserAchievementVo userAchievementVo = new UserAchievementVo();
        BeanUtils.copyProperties(userAchievement, userAchievementVo);
        return userAchievementVo;
    }
}
