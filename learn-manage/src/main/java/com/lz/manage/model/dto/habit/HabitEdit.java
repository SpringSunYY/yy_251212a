package com.lz.manage.model.dto.habit;

import java.io.Serializable;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;
import org.springframework.beans.BeanUtils;
import com.lz.manage.model.domain.Habit;
/**
 * 习惯Vo对象 tb_habit
 *
 * @author ruoyi
 * @date 2025-12-17
 */
@Data
public class HabitEdit implements Serializable
{
    private static final long serialVersionUID = 1L;
    private Long id;
    /** 用户编号 */
    private Long userId;

    /** 习惯名称 */
    private String name;

    /** 次数 */
    private String frequency;

    /** 提醒时间 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    private Date reminderTime;

    /** 描述 */
    private String content;

    /** 状态（0进行中 1完成） */
    private Long status;

    /**
     * 对象转封装类
     *
     * @param habitEdit 编辑对象
     * @return Habit
     */
    public static Habit editToObj(HabitEdit habitEdit) {
        if (habitEdit == null) {
            return null;
        }
        Habit habit = new Habit();
        BeanUtils.copyProperties(habitEdit, habit);
        return habit;
    }
}
