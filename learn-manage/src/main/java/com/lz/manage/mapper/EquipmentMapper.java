package com.lz.manage.mapper;

import java.util.List;
import com.lz.manage.model.domain.Equipment;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;

/**
 * 设备信息Mapper接口
 * 
 * @author ruoyi
 * @date 2025-12-20
 */
public interface EquipmentMapper extends BaseMapper<Equipment>
{
    /**
     * 查询设备信息
     * 
     * @param id 设备信息主键
     * @return 设备信息
     */
    public Equipment selectEquipmentById(Long id);

    /**
     * 查询设备信息列表
     * 
     * @param equipment 设备信息
     * @return 设备信息集合
     */
    public List<Equipment> selectEquipmentList(Equipment equipment);

    /**
     * 新增设备信息
     * 
     * @param equipment 设备信息
     * @return 结果
     */
    public int insertEquipment(Equipment equipment);

    /**
     * 修改设备信息
     * 
     * @param equipment 设备信息
     * @return 结果
     */
    public int updateEquipment(Equipment equipment);

    /**
     * 删除设备信息
     * 
     * @param id 设备信息主键
     * @return 结果
     */
    public int deleteEquipmentById(Long id);

    /**
     * 批量删除设备信息
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteEquipmentByIds(Long[] ids);
}
