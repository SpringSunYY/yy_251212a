package com.lz.manage.model.vo.model;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.lz.manage.model.domain.Model;
import lombok.Data;
import org.springframework.beans.BeanUtils;

import java.io.Serializable;
import java.util.Date;

/**
 * 模式信息Vo对象 tb_model
 *
 * @author ruoyi
 * @date 2025-12-21
 */
@Data
public class ModelVo implements Serializable {
    private static final long serialVersionUID = 1L;

    /**
     * 编号
     */
    private Long id;

    /**
     * 用户编号
     */
    private Long userId;
    private String userName;

    /**
     * 名称
     */
    private String name;

    /**
     * 内容
     */
    private String content;

    /**
     * 备注
     */
    private String remark;

    /**
     * 创建时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd")
    private Date createTime;


    /**
     * 对象转封装类
     *
     * @param model Model实体对象
     * @return ModelVo
     */
    public static ModelVo objToVo(Model model) {
        if (model == null) {
            return null;
        }
        ModelVo modelVo = new ModelVo();
        BeanUtils.copyProperties(model, modelVo);
        return modelVo;
    }
}
