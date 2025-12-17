package com.lz.manage.model.dto.habitCheckin;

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
import com.lz.manage.model.domain.HabitCheckin;
/**
 * 习惯打卡Query对象 tb_habit_checkin
 *
 * @author ruoyi
 * @date 2025-12-17
 */
@Data
public class HabitCheckinQuery implements Serializable
{
    private static final long serialVersionUID = 1L;

    /** 打卡编号 */
    private Long id;

    /** 习惯编号 */
    private Long habitId;

    /** 标题 */
    private String title;

    /** 打卡日期 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    private Date checkinDate;

    /** 创建时间 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    private Date createTime;

    /** 请求参数 */
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    @TableField(exist = false)
    private Map<String, Object> params;

    /**
     * 对象转封装类
     *
     * @param habitCheckinQuery 查询对象
     * @return HabitCheckin
     */
    public static HabitCheckin queryToObj(HabitCheckinQuery habitCheckinQuery) {
        if (habitCheckinQuery == null) {
            return null;
        }
        HabitCheckin habitCheckin = new HabitCheckin();
        BeanUtils.copyProperties(habitCheckinQuery, habitCheckin);
        return habitCheckin;
    }
}
