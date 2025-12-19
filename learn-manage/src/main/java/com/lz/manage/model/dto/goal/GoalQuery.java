package com.lz.manage.model.dto.goal;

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
import com.lz.manage.model.domain.Goal;
/**
 * 目标Query对象 tb_goal
 *
 * @author ruoyi
 * @date 2025-12-17
 */
@Data
public class GoalQuery implements Serializable
{
    private static final long serialVersionUID = 1L;

    /** 目标编号 */
    private Long id;

    /** 目标名称 */
    private String title;

    /** 状态（0进行中 1完成） */
    private String status;

    /** 创建时间 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    private Date createTime;

    /** 更新时间 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    private Date updateTime;

    /** 请求参数 */
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    @TableField(exist = false)
    private Map<String, Object> params;

    /**
     * 对象转封装类
     *
     * @param goalQuery 查询对象
     * @return Goal
     */
    public static Goal queryToObj(GoalQuery goalQuery) {
        if (goalQuery == null) {
            return null;
        }
        Goal goal = new Goal();
        BeanUtils.copyProperties(goalQuery, goal);
        return goal;
    }
}
