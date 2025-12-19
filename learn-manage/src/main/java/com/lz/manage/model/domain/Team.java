package com.lz.manage.model.domain;

import java.io.Serializable;
import java.util.Map;
import java.util.Date;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import com.lz.common.annotation.Excel;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonInclude;
/**
 * 组队对象 tb_team
 *
 * @author ruoyi
 * @date 2025-12-17
 */
@TableName("tb_team")
@Data
public class Team implements Serializable
{
    private static final long serialVersionUID = 1L;

    /** 队伍编号 */
    @Excel(name = "队伍编号")
    @TableId(value = "id", type = IdType.ASSIGN_ID)
    private Long id;

    /** 队伍名称 */
    @Excel(name = "队伍名称")
    private String name;

    /** 队长 */
    @Excel(name = "队长",type = Excel.Type.IMPORT)
    private Long userId;
    @Excel(name = "队长",type = Excel.Type.EXPORT)
    @TableField(exist = false)
    private String userName;

    /** 描述 */
    @Excel(name = "描述")
    private String content;

    /** 创建时间 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "创建时间", width = 30, dateFormat = "yyyy-MM-dd")
    private Date createTime;

    /** 请求参数 */
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    @TableField(exist = false)
    private Map<String, Object> params;
}
