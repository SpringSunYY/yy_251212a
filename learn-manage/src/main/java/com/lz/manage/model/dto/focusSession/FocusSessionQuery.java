package com.lz.manage.model.dto.focusSession;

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
import com.lz.manage.model.domain.FocusSession;
/**
 * 专注记录Query对象 tb_focus_session
 *
 * @author ruoyi
 * @date 2025-12-17
 */
@Data
public class FocusSessionQuery implements Serializable
{
    private static final long serialVersionUID = 1L;

    /** 专注编号 */
    private Long id;

    /** 专注标题 */
    private String focusTitle;

    /** 专注模式 */
    private String focusMode;

    /** 创建时间 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    private Date createTime;

    /** 更新时间 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    private Date updateTime;

    /** 请求参数 */
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    @TableField(exist = false)
    private Map<String, Object> params;

    /**
     * 对象转封装类
     *
     * @param focusSessionQuery 查询对象
     * @return FocusSession
     */
    public static FocusSession queryToObj(FocusSessionQuery focusSessionQuery) {
        if (focusSessionQuery == null) {
            return null;
        }
        FocusSession focusSession = new FocusSession();
        BeanUtils.copyProperties(focusSessionQuery, focusSession);
        return focusSession;
    }
}
