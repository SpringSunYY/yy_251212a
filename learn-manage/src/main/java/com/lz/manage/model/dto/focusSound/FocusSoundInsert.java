package com.lz.manage.model.dto.focusSound;

import java.io.Serializable;
import lombok.Data;
import org.springframework.beans.BeanUtils;
import com.lz.manage.model.domain.FocusSound;
/**
 * 专注音效Vo对象 tb_focus_sound
 *
 * @author ruoyi
 * @date 2025-12-17
 */
@Data
public class FocusSoundInsert implements Serializable
{
    private static final long serialVersionUID = 1L;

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
     * @param focusSoundInsert 插入对象
     * @return FocusSoundInsert
     */
    public static FocusSound insertToObj(FocusSoundInsert focusSoundInsert) {
        if (focusSoundInsert == null) {
            return null;
        }
        FocusSound focusSound = new FocusSound();
        BeanUtils.copyProperties(focusSoundInsert, focusSound);
        return focusSound;
    }
}
