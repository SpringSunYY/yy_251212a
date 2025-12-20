package com.lz.manage.service;

import java.util.List;
import com.lz.manage.model.domain.Equipment;
import com.lz.manage.model.vo.equipment.EquipmentVo;
import com.lz.manage.model.dto.equipment.EquipmentQuery;

import com.baomidou.mybatisplus.extension.service.IService;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
/**
 * 设备信息Service接口
 * 
 * @author ruoyi
 * @date 2025-12-20
 */
public interface IEquipmentService extends IService<Equipment>
{
    //region mybatis代码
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
     * 批量删除设备信息
     * 
     * @param ids 需要删除的设备信息主键集合
     * @return 结果
     */
    public int deleteEquipmentByIds(Long[] ids);

    /**
     * 删除设备信息信息
     * 
     * @param id 设备信息主键
     * @return 结果
     */
    public int deleteEquipmentById(Long id);
    //endregion
    /**
     * 获取查询条件
     *
     * @param equipmentQuery 查询条件对象
     * @return 查询条件
     */
    QueryWrapper<Equipment> getQueryWrapper(EquipmentQuery equipmentQuery);

    /**
     * 转换vo
     *
     * @param equipmentList Equipment集合
     * @return EquipmentVO集合
     */
    List<EquipmentVo> convertVoList(List<Equipment> equipmentList);

    /**
     * 导入设备信息数据
     *
     * @param equipmentList 设备信息数据列表
     * @param isUpdateSupport 是否更新支持，如果已存在，则进行更新数据
     * @param operName 操作用户
     * @return 结果
     */
    public String importEquipmentData(List<Equipment> equipmentList, Boolean isUpdateSupport, String operName);
}
