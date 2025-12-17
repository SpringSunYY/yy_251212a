package com.lz.manage.model.dto.focusInterrupt;

import java.io.Serializable;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;
import org.springframework.beans.BeanUtils;
import com.lz.manage.model.domain.FocusInterrupt;
/**
 * 干扰屏蔽Vo对象 tb_focus_interrupt
 *
 * @author ruoyi
 * @date 2025-12-17
 */
@Data
public class FocusInterruptInsert implements Serializable
{
    private static final long serialVersionUID = 1L;

    /** 用户编号 */
    private Long userId;

    /** 干扰标题 */
    private String focusTitle;

    /** 开始时间 */
   @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date startTime;

    /** 结束时间 */
@JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date endTime;

    /** 时长 */
    private Long duration;

    /** 描述 */
    private String content;

    /**
     * 对象转封装类
     *
     * @param focusInterruptInsert 插入对象
     * @return FocusInterruptInsert
     */
    public static FocusInterrupt insertToObj(FocusInterruptInsert focusInterruptInsert) {
        if (focusInterruptInsert == null) {
            return null;
        }
        FocusInterrupt focusInterrupt = new FocusInterrupt();
        BeanUtils.copyProperties(focusInterruptInsert, focusInterrupt);
        return focusInterrupt;
    }
}
