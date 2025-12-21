package com.lz.manage.model.dto.synchronous;

import java.io.Serializable;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;
import org.springframework.beans.BeanUtils;
import com.lz.manage.model.domain.Synchronous;
/**
 * 同步信息Vo对象 tb_synchronous
 *
 * @author ruoyi
 * @date 2025-12-21
 */
@Data
public class SynchronousInsert implements Serializable
{
    private static final long serialVersionUID = 1L;

    /** 名称 */
    private String name;

    /** 内容 */
    private String content;

    /** 备注 */
    private String remark;

    /**
     * 对象转封装类
     *
     * @param synchronousInsert 插入对象
     * @return SynchronousInsert
     */
    public static Synchronous insertToObj(SynchronousInsert synchronousInsert) {
        if (synchronousInsert == null) {
            return null;
        }
        Synchronous synchronous = new Synchronous();
        BeanUtils.copyProperties(synchronousInsert, synchronous);
        return synchronous;
    }
}
