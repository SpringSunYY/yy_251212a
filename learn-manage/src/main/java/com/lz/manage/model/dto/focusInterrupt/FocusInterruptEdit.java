package com.lz.manage.model.dto.focusInterrupt;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.lz.manage.model.domain.FocusInterrupt;
import lombok.Data;
import org.springframework.beans.BeanUtils;

import java.io.Serializable;
import java.util.Date;

/**
 * 干扰屏蔽Vo对象 tb_focus_interrupt
 *
 * @author ruoyi
 * @date 2025-12-17
 */
@Data
public class FocusInterruptEdit implements Serializable {
    private static final long serialVersionUID = 1L;
    private Long id;
    /**
     * 用户编号
     */
    private Long userId;

    /**
     * 干扰标题
     */
    private String focusTitle;

    /**
     * 开始时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date startTime;

    /**
     * 结束时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date endTime;

    /**
     * 时长
     */
    private Long duration;

    /**
     * 描述
     */
    private String content;

    /**
     * 对象转封装类
     *
     * @param focusInterruptEdit 编辑对象
     * @return FocusInterrupt
     */
    public static FocusInterrupt editToObj(FocusInterruptEdit focusInterruptEdit) {
        if (focusInterruptEdit == null) {
            return null;
        }
        FocusInterrupt focusInterrupt = new FocusInterrupt();
        BeanUtils.copyProperties(focusInterruptEdit, focusInterrupt);
        return focusInterrupt;
    }
}
