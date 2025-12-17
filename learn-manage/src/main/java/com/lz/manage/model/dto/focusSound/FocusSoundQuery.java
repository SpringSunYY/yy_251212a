package com.lz.manage.model.dto.focusSound;

import java.util.Map;
import java.io.Serializable;
import lombok.Data;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonInclude;
import org.springframework.beans.BeanUtils;
import com.baomidou.mybatisplus.annotation.TableField;
import com.lz.manage.model.domain.FocusSound;
/**
 * 专注音效Query对象 tb_focus_sound
 *
 * @author ruoyi
 * @date 2025-12-17
 */
@Data
public class FocusSoundQuery implements Serializable
{
    private static final long serialVersionUID = 1L;

    /** 音效编号 */
    private Long id;

    /** 音效名称 */
    private String name;

    /** 请求参数 */
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    @TableField(exist = false)
    private Map<String, Object> params;

    /**
     * 对象转封装类
     *
     * @param focusSoundQuery 查询对象
     * @return FocusSound
     */
    public static FocusSound queryToObj(FocusSoundQuery focusSoundQuery) {
        if (focusSoundQuery == null) {
            return null;
        }
        FocusSound focusSound = new FocusSound();
        BeanUtils.copyProperties(focusSoundQuery, focusSound);
        return focusSound;
    }
}
