package com.lz.manage.model.vo.focusSession;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.lz.manage.model.domain.FocusSession;
import lombok.Data;
import org.springframework.beans.BeanUtils;

import java.io.Serializable;
import java.util.Date;

/**
 * 专注记录Vo对象 tb_focus_session
 *
 * @author ruoyi
 * @date 2025-12-17
 */
@Data
public class FocusSessionVo implements Serializable {
    private static final long serialVersionUID = 1L;

    /**
     * 专注编号
     */
    private Long id;

    /**
     * 用户编号
     */
    private Long userId;
    private String userName;

    /**
     * 专注标题
     */
    private String focusTitle;

    /**
     * 专注密码
     */
    private String focusPassword;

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
     * 专注时长（秒）
     */
    private Long duration;

    /**
     * 专注模式
     */
    private String focusMode;

    /**
     * 描述
     */
    private String content;

    /**
     * 创建时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd")
    private Date createTime;

    /**
     * 更新时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd")
    private Date updateTime;


    /**
     * 对象转封装类
     *
     * @param focusSession FocusSession实体对象
     * @return FocusSessionVo
     */
    public static FocusSessionVo objToVo(FocusSession focusSession) {
        if (focusSession == null) {
            return null;
        }
        FocusSessionVo focusSessionVo = new FocusSessionVo();
        BeanUtils.copyProperties(focusSession, focusSessionVo);
        return focusSessionVo;
    }
}
