package com.lz.manage.model.dto.focusSession;

import java.io.Serializable;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;
import org.springframework.beans.BeanUtils;
import com.lz.manage.model.domain.FocusSession;
/**
 * 专注记录Vo对象 tb_focus_session
 *
 * @author ruoyi
 * @date 2025-12-17
 */
@Data
public class FocusSessionEdit implements Serializable
{
    private static final long serialVersionUID = 1L;
    private Long id;
    /** 用户编号 */
    private Long userId;

    /** 专注标题 */
    private String focusTitle;

    /** 专注密码 */
    private String focusPassword;

    /** 开始时间 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date startTime;

    /** 结束时间 */
     @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date endTime;

    /** 专注时长（秒） */
    private Long duration;

    /** 专注模式 */
    private String focusMode;

    /** 描述 */
    private String content;

    /**
     * 对象转封装类
     *
     * @param focusSessionEdit 编辑对象
     * @return FocusSession
     */
    public static FocusSession editToObj(FocusSessionEdit focusSessionEdit) {
        if (focusSessionEdit == null) {
            return null;
        }
        FocusSession focusSession = new FocusSession();
        BeanUtils.copyProperties(focusSessionEdit, focusSession);
        return focusSession;
    }
}
