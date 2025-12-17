package com.lz.manage.model.domain;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.lz.common.annotation.Excel;
import lombok.Data;

import java.io.Serializable;
import java.util.Date;
import java.util.Map;

/**
 * 待办事项对象 tb_todo_task
 *
 * @author ruoyi
 * @date 2025-12-17
 */
@TableName("tb_todo_task")
@Data
public class TodoTask implements Serializable {
    private static final long serialVersionUID = 1L;

    /**
     * 待办编号
     */
    @Excel(name = "待办编号")
    @TableId(value = "id", type = IdType.ASSIGN_ID)
    private Long id;

    /**
     * 用户编号
     */
    @Excel(name = "用户编号")
    private Long userId;

    @Excel(name = "用户名称", type = Excel.Type.EXPORT)
    @TableField(exist = false)
    private String userName;

    /**
     * 待办标题
     */
    @Excel(name = "待办标题")
    private String title;

    /**
     * 计划时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "计划时间", width = 30, dateFormat = "yyyy-MM-dd")
    private Date planTime;

    /**
     * 描述
     */
    @Excel(name = "描述")
    private String content;

    /**
     * 优先级
     */
    @Excel(name = "优先级")
    private String priority;

    /**
     * 状态（0未完成 1完成）
     */
    @Excel(name = "状态", readConverterExp = "0=未完成,1=完成", dictType = "learn_status")
    private String status;

    /**
     * 截止时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "截止时间", width = 30, dateFormat = "yyyy-MM-dd")
    private Date dueTime;

    /**
     * 创建时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "创建时间", width = 30, dateFormat = "yyyy-MM-dd")
    private Date createTime;

    /**
     * 更新时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "更新时间", width = 30, dateFormat = "yyyy-MM-dd")
    private Date updateTime;

    /**
     * 请求参数
     */
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    @TableField(exist = false)
    private Map<String, Object> params;
}
