package com.lz.manage.model.vo.habitCheckin;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.lz.manage.model.domain.HabitCheckin;
import lombok.Data;
import org.springframework.beans.BeanUtils;

import java.io.Serializable;
import java.util.Date;

/**
 * 习惯打卡Vo对象 tb_habit_checkin
 *
 * @author ruoyi
 * @date 2025-12-17
 */
@Data
public class HabitCheckinVo implements Serializable {
    private static final long serialVersionUID = 1L;

    /**
     * 打卡编号
     */
    private Long id;

    /**
     * 习惯编号
     */
    private Long habitId;
    private String habitName;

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
     * 对象转封装类
     *
     * @param habitCheckin HabitCheckin实体对象
     * @return HabitCheckinVo
     */
    public static HabitCheckinVo objToVo(HabitCheckin habitCheckin) {
        if (habitCheckin == null) {
            return null;
        }
        HabitCheckinVo habitCheckinVo = new HabitCheckinVo();
        BeanUtils.copyProperties(habitCheckin, habitCheckinVo);
        return habitCheckinVo;
    }
}
