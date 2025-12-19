package com.lz.manage.model.dto.habit;

import com.baomidou.mybatisplus.annotation.TableField;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.lz.manage.model.domain.Habit;
import lombok.Data;
import org.springframework.beans.BeanUtils;

import java.io.Serializable;
import java.util.Date;
import java.util.Map;

/**
 * 习惯Query对象 tb_habit
 *
 * @author ruoyi
 * @date 2025-12-17
 */
@Data
public class HabitQuery implements Serializable {
    private static final long serialVersionUID = 1L;

    /**
     * 习惯编号
     */
    private Long id;

    /**
     * 习惯名称
     */
    private String name;

    /**
     * 状态（0进行中 1完成）
     */
    private String status;

    /**
     * 创建时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd")
    private Date createTime;

    /**
     * 更新时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd")
    private Date updateTime;

    /**
     * 请求参数
     */
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    @TableField(exist = false)
    private Map<String, Object> params;

    /**
     * 对象转封装类
     *
     * @param habitQuery 查询对象
     * @return Habit
     */
    public static Habit queryToObj(HabitQuery habitQuery) {
        if (habitQuery == null) {
            return null;
        }
        Habit habit = new Habit();
        BeanUtils.copyProperties(habitQuery, habit);
        return habit;
    }
}
