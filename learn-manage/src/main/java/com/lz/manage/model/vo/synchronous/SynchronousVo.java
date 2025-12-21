package com.lz.manage.model.vo.synchronous;

import java.io.Serializable;
import java.util.Date;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;
import com.lz.common.annotation.Excel;
import org.springframework.beans.BeanUtils;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.lz.manage.model.domain.Synchronous;
/**
 * 同步信息Vo对象 tb_synchronous
 *
 * @author ruoyi
 * @date 2025-12-21
 */
@Data
public class SynchronousVo implements Serializable
{
    private static final long serialVersionUID = 1L;

    /** 编号 */
    private Long id;

    /** 用户编号 */
    private Long userId;

    private String userName;
    /** 名称 */
    private String name;

    /** 内容 */
    private String content;

    /** 备注 */
    private String remark;

    /** 创建时间 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    private Date createTime;

    /** 更新时间 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    private Date updateTime;


     /**
     * 对象转封装类
     *
     * @param synchronous Synchronous实体对象
     * @return SynchronousVo
     */
    public static SynchronousVo objToVo(Synchronous synchronous) {
        if (synchronous == null) {
            return null;
        }
        SynchronousVo synchronousVo = new SynchronousVo();
        BeanUtils.copyProperties(synchronous, synchronousVo);
        return synchronousVo;
    }
}
