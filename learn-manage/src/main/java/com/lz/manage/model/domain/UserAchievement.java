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
 * 用户成就对象 tb_user_achievement
 *
 * @author ruoyi
 * @date 2025-12-17
 */
@TableName("tb_user_achievement")
@Data
public class UserAchievement implements Serializable {
    private static final long serialVersionUID = 1L;

    /**
     * 编号
     */
    @Excel(name = "编号")
    @TableId(value = "id", type = IdType.ASSIGN_ID)
    private Long id;

    /**
     * 用户编号
     */
    @Excel(name = "用户编号", type = Excel.Type.IMPORT)
    private Long userId;
    @Excel(name = "用户名称", type = Excel.Type.EXPORT)
    @TableField(exist = false)
    private String userName;

    /**
     * 成就编号
     */
    @Excel(name = "成就编号", type = Excel.Type.IMPORT)
    private Long achievementId;
    @Excel(name = "成就名称", type = Excel.Type.EXPORT)
    @TableField(exist = false)
    private String achievementName;

    /**
     * 解锁时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "解锁时间", width = 30, dateFormat = "yyyy-MM-dd")
    private Date unlockTime;

    /**
     * 请求参数
     */
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    @TableField(exist = false)
    private Map<String, Object> params;
}
