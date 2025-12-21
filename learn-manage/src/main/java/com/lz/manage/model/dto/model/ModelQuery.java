package com.lz.manage.model.dto.model;

import java.util.Map;
import java.io.Serializable;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonInclude;
import org.springframework.beans.BeanUtils;
import com.baomidou.mybatisplus.annotation.TableField;
import com.lz.manage.model.domain.Model;
/**
 * 模式信息Query对象 tb_model
 *
 * @author ruoyi
 * @date 2025-12-21
 */
@Data
public class ModelQuery implements Serializable
{
    private static final long serialVersionUID = 1L;

    /** 编号 */
    private Long id;

    /** 名称 */
    private String name;

    /** 内容 */
    private String content;

    /** 创建时间 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    private Date createTime;

    /** 请求参数 */
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    @TableField(exist = false)
    private Map<String, Object> params;

    /**
     * 对象转封装类
     *
     * @param modelQuery 查询对象
     * @return Model
     */
    public static Model queryToObj(ModelQuery modelQuery) {
        if (modelQuery == null) {
            return null;
        }
        Model model = new Model();
        BeanUtils.copyProperties(modelQuery, model);
        return model;
    }
}
