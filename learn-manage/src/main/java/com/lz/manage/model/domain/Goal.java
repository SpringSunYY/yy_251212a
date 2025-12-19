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
 * 目标对象 tb_goal
 *
 * @author ruoyi
 * @date 2025-12-17
 */
@TableName("tb_goal")
@Data
public class Goal implements Serializable {
    private static final long serialVersionUID = 1L;

    /**
     * 目标编号
     */
    @Excel(name = "目标编号")
    @TableId(value = "id", type = IdType.ASSIGN_ID)
    private Long id;

    /**
     * 用户编号
     */
    @Excel(name = "用户编号",type = Excel.Type.IMPORT)
    private Long userId;
    @Excel(name = "用户名称",type = Excel.Type.EXPORT)
    @TableField(exist = false)
    private String userName;

    /**
     * 目标名称
     */
    @Excel(name = "目标名称")
    private String title;

    /**
     * 开始日期
     */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "开始日期", width = 30, dateFormat = "yyyy-MM-dd")
    private Date startDate;

    /**
     * 结束日期
     */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "结束日期", width = 30, dateFormat = "yyyy-MM-dd")
    private Date endDate;

    /**
     * 描述
     */
    @Excel(name = "描述")
    private String content;

    /**
     * 状态（0进行中 1完成）
     */
    @Excel(name = "状态", readConverterExp = "0=进行中,1=完成", dictType = "learn_status")
    private String status;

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
