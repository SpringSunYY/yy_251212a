package com.lz.manage.model.dto.goal;

import java.io.Serializable;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;
import org.springframework.beans.BeanUtils;
import com.lz.manage.model.domain.Goal;
/**
 * 目标Vo对象 tb_goal
 *
 * @author ruoyi
 * @date 2025-12-17
 */
@Data
public class GoalEdit implements Serializable
{
    private static final long serialVersionUID = 1L;
    private Long id;
    /** 用户编号 */
    private Long userId;

    /** 目标名称 */
    private String title;

    /** 开始日期 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    private Date startDate;

    /** 结束日期 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    private Date endDate;

    /** 描述 */
    private String content;

    /** 状态（0进行中 1完成） */
    private String status;

    /**
     * 对象转封装类
     *
     * @param goalEdit 编辑对象
     * @return Goal
     */
    public static Goal editToObj(GoalEdit goalEdit) {
        if (goalEdit == null) {
            return null;
        }
        Goal goal = new Goal();
        BeanUtils.copyProperties(goalEdit, goal);
        return goal;
    }
}
