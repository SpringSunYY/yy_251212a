package com.lz.manage.model.vo.achievement;

import java.io.Serializable;
import java.util.Date;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;
import com.lz.common.annotation.Excel;
import org.springframework.beans.BeanUtils;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.lz.manage.model.domain.Achievement;
/**
 * 成就定义Vo对象 tb_achievement
 *
 * @author YY
 * @date 2025-12-17
 */
@Data
public class AchievementVo implements Serializable
{
    private static final long serialVersionUID = 1L;

    /** 成就编号 */
    private Long id;

    /** 用户编号 */
    private Long userId;

    /** 成就名称 */
    private String title;

    /** 描述 */
    private String description;

    /** 创建时间 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    private Date createTime;

    /** 更新时间 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    private Date updateTime;


     /**
     * 对象转封装类
     *
     * @param achievement Achievement实体对象
     * @return AchievementVo
     */
    public static AchievementVo objToVo(Achievement achievement) {
        if (achievement == null) {
            return null;
        }
        AchievementVo achievementVo = new AchievementVo();
        BeanUtils.copyProperties(achievement, achievementVo);
        return achievementVo;
    }
}
