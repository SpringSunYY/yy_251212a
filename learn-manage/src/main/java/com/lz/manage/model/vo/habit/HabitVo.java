package com.lz.manage.model.vo.habit;

import java.io.Serializable;
import java.util.Date;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;
import com.lz.common.annotation.Excel;
import org.springframework.beans.BeanUtils;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.lz.manage.model.domain.Habit;
/**
 * 习惯Vo对象 tb_habit
 *
 * @author ruoyi
 * @date 2025-12-17
 */
@Data
public class HabitVo implements Serializable
{
    private static final long serialVersionUID = 1L;

    /** 习惯编号 */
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

    /** 创建时间 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    private Date createTime;

    /** 更新时间 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    private Date updateTime;


     /**
     * 对象转封装类
     *
     * @param habit Habit实体对象
     * @return HabitVo
     */
    public static HabitVo objToVo(Habit habit) {
        if (habit == null) {
            return null;
        }
        HabitVo habitVo = new HabitVo();
        BeanUtils.copyProperties(habit, habitVo);
        return habitVo;
    }
}
