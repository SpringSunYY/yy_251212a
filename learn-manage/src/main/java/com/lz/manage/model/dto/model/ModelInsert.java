package com.lz.manage.model.dto.model;

import java.io.Serializable;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;
import org.springframework.beans.BeanUtils;
import com.lz.manage.model.domain.Model;
/**
 * 模式信息Vo对象 tb_model
 *
 * @author ruoyi
 * @date 2025-12-21
 */
@Data
public class ModelInsert implements Serializable
{
    private static final long serialVersionUID = 1L;

    /** 名称 */
    private String name;

    /** 内容 */
    private String content;

    /** 备注 */
    private String remark;

    /**
     * 对象转封装类
     *
     * @param modelInsert 插入对象
     * @return ModelInsert
     */
    public static Model insertToObj(ModelInsert modelInsert) {
        if (modelInsert == null) {
            return null;
        }
        Model model = new Model();
        BeanUtils.copyProperties(modelInsert, model);
        return model;
    }
}
