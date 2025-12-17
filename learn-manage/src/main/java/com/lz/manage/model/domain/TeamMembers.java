package com.lz.manage.model.domain;

import java.io.Serializable;
import java.util.Map;
import java.util.Date;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import com.lz.common.annotation.Excel;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonInclude;
/**
 * 队员对象 tb_team_members
 *
 * @author ruoyi
 * @date 2025-12-17
 */
@TableName("tb_team_members")
@Data
public class TeamMembers implements Serializable
{
    private static final long serialVersionUID = 1L;

    /** 队员编号 */
    @TableId(value = "id", type = IdType.ASSIGN_ID)
    private Long id;

    /** 队伍编号 */
    @Excel(name = "队伍编号")
    private Long teamId;

    /** 用户编号 */
    @Excel(name = "用户编号")
    private Long userId;

    /** 请求参数 */
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    @TableField(exist = false)
    private Map<String, Object> params;
}
