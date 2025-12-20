package com.lz.manage.model.vo.equipment;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.lz.manage.model.domain.Equipment;
import lombok.Data;
import org.springframework.beans.BeanUtils;

import java.io.Serializable;
import java.util.Date;

/**
 * 设备信息Vo对象 tb_equipment
 *
 * @author ruoyi
 * @date 2025-12-20
 */
@Data
public class EquipmentVo implements Serializable {
    private static final long serialVersionUID = 1L;

    /**
     * 设备编号
     */
    private Long id;

    /**
     * 用户编号
     */
    private Long userId;
    private String userName;

    /**
     * 设备型号
     */
    private String equipmentCode;

    /**
     * 设备名称
     */
    private String name;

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
     * 对象转封装类
     *
     * @param equipment Equipment实体对象
     * @return EquipmentVo
     */
    public static EquipmentVo objToVo(Equipment equipment) {
        if (equipment == null) {
            return null;
        }
        EquipmentVo equipmentVo = new EquipmentVo();
        BeanUtils.copyProperties(equipment, equipmentVo);
        return equipmentVo;
    }
}
