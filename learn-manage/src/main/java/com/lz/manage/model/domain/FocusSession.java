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
 * 专注记录对象 tb_focus_session
 *
 * @author ruoyi
 * @date 2025-12-17
 */
@TableName("tb_focus_session")
@Data
public class FocusSession implements Serializable
{
    private static final long serialVersionUID = 1L;

    /** 专注编号 */
    @Excel(name = "专注编号")
    @TableId(value = "id", type = IdType.ASSIGN_ID)
    private Long id;

    /** 用户编号 */
    @Excel(name = "用户编号")
    private Long userId;

    /** 专注标题 */
    @Excel(name = "专注标题")
    private String focusTitle;

    /** 专注密码 */
    @Excel(name = "专注密码")
    private String focusPassword;

    /** 开始时间 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "开始时间", width = 30, dateFormat = "yyyy-MM-dd")
    private Date startTime;

    /** 结束时间 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "结束时间", width = 30, dateFormat = "yyyy-MM-dd")
    private Date endTime;

    /** 专注时长（秒） */
    @Excel(name = "专注时长", readConverterExp = "秒=")
    private Long duration;

    /** 专注模式 */
    @Excel(name = "专注模式")
    private String focusMode;

    /** 描述 */
    @Excel(name = "描述")
    private String content;

    /** 创建时间 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "创建时间", width = 30, dateFormat = "yyyy-MM-dd")
    private Date createTime;

    /** 更新时间 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "更新时间", width = 30, dateFormat = "yyyy-MM-dd")
    private Date updateTime;

    /** 请求参数 */
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    @TableField(exist = false)
    private Map<String, Object> params;
}
