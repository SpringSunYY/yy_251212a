package com.lz.manage.model.vo.focusInterrupt;

import java.io.Serializable;
import java.util.Date;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;
import com.lz.common.annotation.Excel;
import org.springframework.beans.BeanUtils;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.lz.manage.model.domain.FocusInterrupt;
/**
 * 干扰屏蔽Vo对象 tb_focus_interrupt
 *
 * @author ruoyi
 * @date 2025-12-17
 */
@Data
public class FocusInterruptVo implements Serializable
{
    private static final long serialVersionUID = 1L;

    /** 专注编号 */
    private Long id;

    /** 用户编号 */
    private Long userId;

    /** 干扰标题 */
    private String focusTitle;

    /** 开始时间 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    private Date startTime;

    /** 结束时间 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    private Date endTime;

    /** 时长 */
    private Long duration;

    /** 描述 */
    private String content;

    /** 创建时间 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    private Date createTime;

    /** 更新时间 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    private Date updateTime;


     /**
     * 对象转封装类
     *
     * @param focusInterrupt FocusInterrupt实体对象
     * @return FocusInterruptVo
     */
    public static FocusInterruptVo objToVo(FocusInterrupt focusInterrupt) {
        if (focusInterrupt == null) {
            return null;
        }
        FocusInterruptVo focusInterruptVo = new FocusInterruptVo();
        BeanUtils.copyProperties(focusInterrupt, focusInterruptVo);
        return focusInterruptVo;
    }
}
