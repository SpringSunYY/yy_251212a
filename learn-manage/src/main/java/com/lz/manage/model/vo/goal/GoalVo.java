package com.lz.manage.model.vo.goal;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.lz.manage.model.domain.Goal;
import lombok.Data;
import org.springframework.beans.BeanUtils;

import java.io.Serializable;
import java.util.Date;

/**
 * 目标Vo对象 tb_goal
 *
 * @author ruoyi
 * @date 2025-12-17
 */
@Data
public class GoalVo implements Serializable {
    private static final long serialVersionUID = 1L;

    /**
     * 目标编号
     */
    private Long id;

    /**
     * 用户编号
     */
    private Long userId;

    private String userName;


    /**
     * 目标名称
     */
    private String title;

    /**
     * 开始日期
     */
    @JsonFormat(pattern = "yyyy-MM-dd")
    private Date startDate;

    /**
     * 结束日期
     */
    @JsonFormat(pattern = "yyyy-MM-dd")
    private Date endDate;

    /**
     * 描述
     */
    private String content;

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
     * 对象转封装类
     *
     * @param goal Goal实体对象
     * @return GoalVo
     */
    public static GoalVo objToVo(Goal goal) {
        if (goal == null) {
            return null;
        }
        GoalVo goalVo = new GoalVo();
        BeanUtils.copyProperties(goal, goalVo);
        return goalVo;
    }
}
