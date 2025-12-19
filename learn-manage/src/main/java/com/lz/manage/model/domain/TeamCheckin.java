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
 * 组队打卡对象 tb_team_checkin
 *
 * @author ruoyi
 * @date 2025-12-17
 */
@TableName("tb_team_checkin")
@Data
public class TeamCheckin implements Serializable {
    private static final long serialVersionUID = 1L;

    /**
     * 打卡编号
     */
    @Excel(name = "打卡编号")
    @TableId(value = "id", type = IdType.ASSIGN_ID)
    private Long id;

    /**
     * 队伍编号
     */
    @Excel(name = "队伍编号", type = Excel.Type.IMPORT)
    private Long teamId;
    @Excel(name = "队伍名称", type = Excel.Type.EXPORT)
    @TableField(exist = false)
    private String teamName;

    /**
     * 用户编号
     */
    @Excel(name = "用户编号", type = Excel.Type.IMPORT)
    private Long userId;
    @Excel(name = "用户名称", type = Excel.Type.EXPORT)
    @TableField(exist = false)
    private String userName;

    /**
     * 标题
     */
    @Excel(name = "标题")
    private String title;

    /**
     * 描述
     */
    @Excel(name = "描述")
    private String content;

    /**
     * 打卡日期
     */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "打卡日期", width = 30, dateFormat = "yyyy-MM-dd")
    private Date checkinDate;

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
