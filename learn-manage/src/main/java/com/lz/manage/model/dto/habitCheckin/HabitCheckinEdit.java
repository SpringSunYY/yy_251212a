package com.lz.manage.model.dto.habitCheckin;

import java.io.Serializable;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;
import org.springframework.beans.BeanUtils;
import com.lz.manage.model.domain.HabitCheckin;
/**
 * 习惯打卡Vo对象 tb_habit_checkin
 *
 * @author ruoyi
 * @date 2025-12-17
 */
@Data
public class HabitCheckinEdit implements Serializable
{
    private static final long serialVersionUID = 1L;
    private Long id;
    /** 习惯编号 */
    private Long habitId;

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
     * @param habitCheckinEdit 编辑对象
     * @return HabitCheckin
     */
    public static HabitCheckin editToObj(HabitCheckinEdit habitCheckinEdit) {
        if (habitCheckinEdit == null) {
            return null;
        }
        HabitCheckin habitCheckin = new HabitCheckin();
        BeanUtils.copyProperties(habitCheckinEdit, habitCheckin);
        return habitCheckin;
    }
}
