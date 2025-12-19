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
 * 学习报告对象 tb_study_report
 *
 * @author ruoyi
 * @date 2025-12-17
 */
@TableName("tb_study_report")
@Data
public class StudyReport implements Serializable {
    private static final long serialVersionUID = 1L;

    /**
     * 报告编号
     */
    @Excel(name = "报告编号")
    @TableId(value = "id", type = IdType.ASSIGN_ID)
    private Long id;

    /**
     * 用户编号
     */
    @Excel(name = "用户编号",type = Excel.Type.IMPORT)
    private Long userId;
    @TableField(exist = false)
    @Excel(name = "用户名称",type = Excel.Type.EXPORT)
    private String userName;

    /**
     * 报告类型（周/月）
     */
    @Excel(name = "报告类型")
    private String reportType;

    /**
     * 报告内容
     */
    @Excel(name = "报告内容")
    private String content;

    /**
     * 评价
     */
    @Excel(name = "评价")
    private String evaluate;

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
