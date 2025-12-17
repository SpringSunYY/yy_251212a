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
 * 学习报告对象 tb_study_report
 *
 * @author ruoyi
 * @date 2025-12-17
 */
@TableName("tb_study_report")
@Data
public class StudyReport implements Serializable
{
    private static final long serialVersionUID = 1L;

    /** 报告编号 */
    @Excel(name = "报告编号")
    @TableId(value = "id", type = IdType.ASSIGN_ID)
    private Long id;

    /** 用户编号 */
    @Excel(name = "用户编号")
    private Long userId;

    /** 报告类型（周/月） */
    @Excel(name = "报告类型", readConverterExp = "周=/月")
    private String reportType;

    /** 报告内容 */
    @Excel(name = "报告内容")
    private String content;

    /** 评价 */
    @Excel(name = "评价")
    private String evaluate;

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
