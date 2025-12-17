package com.lz.manage.model.dto.focusInterrupt;

import java.util.Map;
import java.io.Serializable;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonInclude;
import org.springframework.beans.BeanUtils;
import com.baomidou.mybatisplus.annotation.TableField;
import com.lz.manage.model.domain.FocusInterrupt;
/**
 * 干扰屏蔽Query对象 tb_focus_interrupt
 *
 * @author ruoyi
 * @date 2025-12-17
 */
@Data
public class FocusInterruptQuery implements Serializable
{
    private static final long serialVersionUID = 1L;

    /** 专注编号 */
    private Long id;

    /** 干扰标题 */
    private String focusTitle;

    /** 创建时间 */
@JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date createTime;

    /** 更新时间 */
@JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date updateTime;

    /** 请求参数 */
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    @TableField(exist = false)
    private Map<String, Object> params;

    /**
     * 对象转封装类
     *
     * @param focusInterruptQuery 查询对象
     * @return FocusInterrupt
     */
    public static FocusInterrupt queryToObj(FocusInterruptQuery focusInterruptQuery) {
        if (focusInterruptQuery == null) {
            return null;
        }
        FocusInterrupt focusInterrupt = new FocusInterrupt();
        BeanUtils.copyProperties(focusInterruptQuery, focusInterrupt);
        return focusInterrupt;
    }
}
