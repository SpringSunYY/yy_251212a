package com.lz.manage.model.vo.focusSound;

import java.io.Serializable;
import java.util.Date;
import lombok.Data;
import com.lz.common.annotation.Excel;
import org.springframework.beans.BeanUtils;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.lz.manage.model.domain.FocusSound;
/**
 * 专注音效Vo对象 tb_focus_sound
 *
 * @author ruoyi
 * @date 2025-12-17
 */
@Data
public class FocusSoundVo implements Serializable
{
    private static final long serialVersionUID = 1L;

    /** 音效编号 */
    private Long id;

    /** 用户编号 */
    private Long userId;

    /** 音效名称 */
    private String name;

    /** 描述 */
    private String content;

    /** 文件地址 */
    private String fileUrl;


     /**
     * 对象转封装类
     *
     * @param focusSound FocusSound实体对象
     * @return FocusSoundVo
     */
    public static FocusSoundVo objToVo(FocusSound focusSound) {
        if (focusSound == null) {
            return null;
        }
        FocusSoundVo focusSoundVo = new FocusSoundVo();
        BeanUtils.copyProperties(focusSound, focusSoundVo);
        return focusSoundVo;
    }
}
