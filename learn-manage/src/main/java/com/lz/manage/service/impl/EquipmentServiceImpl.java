package com.lz.manage.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.lz.common.core.domain.entity.SysUser;
import com.lz.common.exception.ServiceException;
import com.lz.common.utils.DateUtils;
import com.lz.common.utils.SecurityUtils;
import com.lz.common.utils.StringUtils;
import com.lz.common.utils.bean.BeanValidators;
import com.lz.common.utils.spring.SpringUtils;
import com.lz.manage.mapper.EquipmentMapper;
import com.lz.manage.model.domain.Equipment;
import com.lz.manage.model.dto.equipment.EquipmentQuery;
import com.lz.manage.model.vo.equipment.EquipmentVo;
import com.lz.manage.service.IEquipmentService;
import com.lz.system.service.ISysUserService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import javax.validation.Validator;
import java.util.*;
import java.util.stream.Collectors;

/**
 * 设备信息Service业务层处理
 *
 * @author ruoyi
 * @date 2025-12-20
 */
@Service
public class EquipmentServiceImpl extends ServiceImpl<EquipmentMapper, Equipment> implements IEquipmentService {
    private static final Logger log = LoggerFactory.getLogger(EquipmentServiceImpl.class);

    /**
     * 导入用户数据校验器
     */
    private static Validator validator;

    @Resource
    private EquipmentMapper equipmentMapper;


    @Resource
    private ISysUserService sysUserService;

    {
        validator = SpringUtils.getBean(Validator.class);
    }

    //region mybatis代码

    /**
     * 查询设备信息
     *
     * @param id 设备信息主键
     * @return 设备信息
     */
    @Override
    public Equipment selectEquipmentById(Long id) {
        return equipmentMapper.selectEquipmentById(id);
    }

    /**
     * 查询设备信息列表
     *
     * @param equipment 设备信息
     * @return 设备信息
     */
    @Override
    public List<Equipment> selectEquipmentList(Equipment equipment) {
        List<Equipment> equipmentList = equipmentMapper.selectEquipmentList(equipment);
        for (Equipment info : equipmentList) {
            SysUser sysUser = sysUserService.selectUserById(info.getUserId());
            if (StringUtils.isNotNull(sysUser)) {
                info.setUserName(sysUser.getUserName());
            }
        }
        return equipmentList;
    }

    /**
     * 新增设备信息
     *
     * @param equipment 设备信息
     * @return 结果
     */
    @Override
    public int insertEquipment(Equipment equipment) {
        equipment.setUserId(SecurityUtils.getUserId());
        equipment.setCreateTime(DateUtils.getNowDate());
        return equipmentMapper.insertEquipment(equipment);
    }

    /**
     * 修改设备信息
     *
     * @param equipment 设备信息
     * @return 结果
     */
    @Override
    public int updateEquipment(Equipment equipment) {
        return equipmentMapper.updateEquipment(equipment);
    }

    /**
     * 批量删除设备信息
     *
     * @param ids 需要删除的设备信息主键
     * @return 结果
     */
    @Override
    public int deleteEquipmentByIds(Long[] ids) {
        return equipmentMapper.deleteEquipmentByIds(ids);
    }

    /**
     * 删除设备信息信息
     *
     * @param id 设备信息主键
     * @return 结果
     */
    @Override
    public int deleteEquipmentById(Long id) {
        return equipmentMapper.deleteEquipmentById(id);
    }

    //endregion
    @Override
    public QueryWrapper<Equipment> getQueryWrapper(EquipmentQuery equipmentQuery) {
        QueryWrapper<Equipment> queryWrapper = new QueryWrapper<>();
        //如果不使用params可以删除
        Map<String, Object> params = equipmentQuery.getParams();
        if (StringUtils.isNull(params)) {
            params = new HashMap<>();
        }
        Long id = equipmentQuery.getId();
        queryWrapper.eq(StringUtils.isNotNull(id), "id", id);

        String equipmentCode = equipmentQuery.getEquipmentCode();
        queryWrapper.eq(StringUtils.isNotEmpty(equipmentCode), "equipment_code", equipmentCode);

        String name = equipmentQuery.getName();
        queryWrapper.like(StringUtils.isNotEmpty(name), "name", name);

        Date createTime = equipmentQuery.getCreateTime();
        queryWrapper.between(StringUtils.isNotNull(params.get("beginCreateTime")) && StringUtils.isNotNull(params.get("endCreateTime")), "create_time", params.get("beginCreateTime"), params.get("endCreateTime"));

        return queryWrapper;
    }

    @Override
    public List<EquipmentVo> convertVoList(List<Equipment> equipmentList) {
        if (StringUtils.isEmpty(equipmentList)) {
            return Collections.emptyList();
        }
        return equipmentList.stream().map(EquipmentVo::objToVo).collect(Collectors.toList());
    }

    /**
     * 导入设备信息数据
     *
     * @param equipmentList   设备信息数据列表
     * @param isUpdateSupport 是否更新支持，如果已存在，则进行更新数据
     * @param operName        操作用户
     * @return 结果
     */
    @Override
    public String importEquipmentData(List<Equipment> equipmentList, Boolean isUpdateSupport, String operName) {
        if (StringUtils.isNull(equipmentList) || equipmentList.size() == 0) {
            throw new ServiceException("导入设备信息数据不能为空！");
        }
        int successNum = 0;
        int failureNum = 0;
        StringBuilder successMsg = new StringBuilder();
        StringBuilder failureMsg = new StringBuilder();
        for (Equipment equipment : equipmentList) {
            try {
                // 验证是否存在这个设备信息
                Long id = equipment.getId();
                Equipment equipmentExist = null;
                if (StringUtils.isNotNull(id)) {
                    equipmentExist = equipmentMapper.selectEquipmentById(id);
                }
                if (StringUtils.isNull(equipmentExist)) {
                    BeanValidators.validateWithException(validator, equipment);
                    equipment.setCreateTime(DateUtils.getNowDate());
                    equipmentMapper.insertEquipment(equipment);
                    successNum++;
                    String idStr = StringUtils.isNotNull(id) ? id.toString() : "新记录";
                    successMsg.append("<br/>" + successNum + "、设备信息 " + idStr + " 导入成功");
                } else if (isUpdateSupport) {
                    BeanValidators.validateWithException(validator, equipment);
                    equipmentMapper.updateEquipment(equipment);
                    successNum++;
                    successMsg.append("<br/>" + successNum + "、设备信息 " + id.toString() + " 更新成功");
                } else {
                    failureNum++;
                    String idStr = StringUtils.isNotNull(id) ? id.toString() : "未知";
                    failureMsg.append("<br/>" + failureNum + "、设备信息 " + idStr + " 已存在");
                }
            } catch (Exception e) {
                failureNum++;
                Long id = equipment.getId();
                String idStr = StringUtils.isNotNull(id) ? id.toString() : "未知";
                String msg = "<br/>" + failureNum + "、设备信息 " + idStr + " 导入失败：";
                failureMsg.append(msg + e.getMessage());
                log.error(msg, e);
            }
        }
        if (failureNum > 0) {
            failureMsg.insert(0, "很抱歉，导入失败！共 " + failureNum + " 条数据格式不正确，错误如下：");
            throw new ServiceException(failureMsg.toString());
        } else {
            successMsg.insert(0, "恭喜您，数据已全部导入成功！共 " + successNum + " 条，数据如下：");
        }
        return successMsg.toString();
    }

}
