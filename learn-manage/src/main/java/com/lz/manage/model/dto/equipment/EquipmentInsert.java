package com.lz.manage.model.dto.equipment;

import java.io.Serializable;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;
import org.springframework.beans.BeanUtils;
import com.lz.manage.model.domain.Equipment;
/**
 * 设备信息Vo对象 tb_equipment
 *
 * @author ruoyi
 * @date 2025-12-20
 */
@Data
public class EquipmentInsert implements Serializable
{
    private static final long serialVersionUID = 1L;

    /** 用户编号 */
    private Long userId;

    /** 设备型号 */
    private String equipmentCode;

    /** 设备名称 */
    private String name;

    /** 描述 */
    private String content;

    /**
     * 对象转封装类
     *
     * @param equipmentInsert 插入对象
     * @return EquipmentInsert
     */
    public static Equipment insertToObj(EquipmentInsert equipmentInsert) {
        if (equipmentInsert == null) {
            return null;
        }
        Equipment equipment = new Equipment();
        BeanUtils.copyProperties(equipmentInsert, equipment);
        return equipment;
    }
}
