package com.lz.manage.model.dto.focusSound;

import com.lz.manage.model.domain.FocusSound;
import lombok.Data;
import org.springframework.beans.BeanUtils;

import java.io.Serializable;

/**
 * 专注音效Vo对象 tb_focus_sound
 *
 * @author ruoyi
 * @date 2025-12-17
 */
@Data
public class FocusSoundEdit implements Serializable {
    private static final long serialVersionUID = 1L;
    private Long id;
    /**
     * 用户编号
     */
    private Long userId;

    /**
     * 音效名称
     */
    private String name;

    /**
     * 描述
     */
    private String content;

    /**
     * 文件地址
     */
    private String fileUrl;

    /**
     * 对象转封装类
     *
     * @param focusSoundEdit 编辑对象
     * @return FocusSound
     */
    public static FocusSound editToObj(FocusSoundEdit focusSoundEdit) {
        if (focusSoundEdit == null) {
            return null;
        }
        FocusSound focusSound = new FocusSound();
        BeanUtils.copyProperties(focusSoundEdit, focusSound);
        return focusSound;
    }
}
