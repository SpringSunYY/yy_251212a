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
 * 专注音效对象 tb_focus_sound
 *
 * @author ruoyi
 * @date 2025-12-17
 */
@TableName("tb_focus_sound")
@Data
public class FocusSound implements Serializable
{
    private static final long serialVersionUID = 1L;

    /** 音效编号 */
    @Excel(name = "音效编号")
    @TableId(value = "id", type = IdType.ASSIGN_ID)
    private Long id;

    /** 用户编号 */
    @Excel(name = "用户编号")
    private Long userId;

    /** 音效名称 */
    @Excel(name = "音效名称")
    private String name;

    /** 描述 */
    @Excel(name = "描述")
    private String content;

    /** 文件地址 */
    @Excel(name = "文件地址")
    private String fileUrl;

    /** 请求参数 */
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    @TableField(exist = false)
    private Map<String, Object> params;
}
