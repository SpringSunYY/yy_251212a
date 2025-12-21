package com.lz.manage.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.lz.common.annotation.DataScope;
import com.lz.common.core.domain.entity.SysUser;
import com.lz.common.exception.ServiceException;
import com.lz.common.utils.DateUtils;
import com.lz.common.utils.SecurityUtils;
import com.lz.common.utils.StringUtils;
import com.lz.common.utils.bean.BeanValidators;
import com.lz.common.utils.spring.SpringUtils;
import com.lz.manage.mapper.ModelMapper;
import com.lz.manage.model.domain.Model;
import com.lz.manage.model.dto.model.ModelQuery;
import com.lz.manage.model.vo.model.ModelVo;
import com.lz.manage.service.IModelService;
import com.lz.system.service.ISysUserService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import javax.validation.Validator;
import java.util.*;
import java.util.stream.Collectors;

/**
 * 模式信息Service业务层处理
 *
 * @author ruoyi
 * @date 2025-12-21
 */
@Service
public class ModelServiceImpl extends ServiceImpl<ModelMapper, Model> implements IModelService {
    private static final Logger log = LoggerFactory.getLogger(ModelServiceImpl.class);

    /**
     * 导入用户数据校验器
     */
    private static Validator validator;

    @Resource
    private ModelMapper modelMapper;


    @Resource
    private ISysUserService sysUserService;

    {
        validator = SpringUtils.getBean(Validator.class);
    }

    //region mybatis代码

    /**
     * 查询模式信息
     *
     * @param id 模式信息主键
     * @return 模式信息
     */
    @Override
    public Model selectModelById(Long id) {
        return modelMapper.selectModelById(id);
    }

    /**
     * 查询模式信息列表
     *
     * @param model 模式信息
     * @return 模式信息
     */
    @DataScope(deptAlias = "tb_model", userAlias = "tb_model")
    @Override
    public List<Model> selectModelList(Model model) {
        List<Model> models = modelMapper.selectModelList(model);
        for (Model info : models) {
            SysUser sysUser = sysUserService.selectUserById(info.getUserId());
            if (StringUtils.isNotNull(sysUser)) {
                info.setUserName(sysUser.getUserName());
            }
        }
        return models;
    }

    /**
     * 新增模式信息
     *
     * @param model 模式信息
     * @return 结果
     */
    @Override
    public int insertModel(Model model) {
        model.setUserId(SecurityUtils.getUserId());
        model.setCreateTime(DateUtils.getNowDate());
        return modelMapper.insertModel(model);
    }

    /**
     * 修改模式信息
     *
     * @param model 模式信息
     * @return 结果
     */
    @Override
    public int updateModel(Model model) {
        return modelMapper.updateModel(model);
    }

    /**
     * 批量删除模式信息
     *
     * @param ids 需要删除的模式信息主键
     * @return 结果
     */
    @Override
    public int deleteModelByIds(Long[] ids) {
        return modelMapper.deleteModelByIds(ids);
    }

    /**
     * 删除模式信息信息
     *
     * @param id 模式信息主键
     * @return 结果
     */
    @Override
    public int deleteModelById(Long id) {
        return modelMapper.deleteModelById(id);
    }

    //endregion
    @Override
    public QueryWrapper<Model> getQueryWrapper(ModelQuery modelQuery) {
        QueryWrapper<Model> queryWrapper = new QueryWrapper<>();
        //如果不使用params可以删除
        Map<String, Object> params = modelQuery.getParams();
        if (StringUtils.isNull(params)) {
            params = new HashMap<>();
        }
        Long id = modelQuery.getId();
        queryWrapper.eq(StringUtils.isNotNull(id), "id", id);

        String name = modelQuery.getName();
        queryWrapper.like(StringUtils.isNotEmpty(name), "name", name);

        String content = modelQuery.getContent();
        queryWrapper.eq(StringUtils.isNotEmpty(content), "content", content);

        Date createTime = modelQuery.getCreateTime();
        queryWrapper.between(StringUtils.isNotNull(params.get("beginCreateTime")) && StringUtils.isNotNull(params.get("endCreateTime")), "create_time", params.get("beginCreateTime"), params.get("endCreateTime"));

        return queryWrapper;
    }

    @Override
    public List<ModelVo> convertVoList(List<Model> modelList) {
        if (StringUtils.isEmpty(modelList)) {
            return Collections.emptyList();
        }
        return modelList.stream().map(ModelVo::objToVo).collect(Collectors.toList());
    }

    /**
     * 导入模式信息数据
     *
     * @param modelList       模式信息数据列表
     * @param isUpdateSupport 是否更新支持，如果已存在，则进行更新数据
     * @param operName        操作用户
     * @return 结果
     */
    @Override
    public String importModelData(List<Model> modelList, Boolean isUpdateSupport, String operName) {
        if (StringUtils.isNull(modelList) || modelList.size() == 0) {
            throw new ServiceException("导入模式信息数据不能为空！");
        }
        int successNum = 0;
        int failureNum = 0;
        StringBuilder successMsg = new StringBuilder();
        StringBuilder failureMsg = new StringBuilder();
        for (Model model : modelList) {
            try {
                // 验证是否存在这个模式信息
                Long id = model.getId();
                Model modelExist = null;
                if (StringUtils.isNotNull(id)) {
                    modelExist = modelMapper.selectModelById(id);
                }
                if (StringUtils.isNull(modelExist)) {
                    BeanValidators.validateWithException(validator, model);
                    model.setCreateTime(DateUtils.getNowDate());
                    modelMapper.insertModel(model);
                    successNum++;
                    String idStr = StringUtils.isNotNull(id) ? id.toString() : "新记录";
                    successMsg.append("<br/>" + successNum + "、模式信息 " + idStr + " 导入成功");
                } else if (isUpdateSupport) {
                    BeanValidators.validateWithException(validator, model);
                    modelMapper.updateModel(model);
                    successNum++;
                    successMsg.append("<br/>" + successNum + "、模式信息 " + id.toString() + " 更新成功");
                } else {
                    failureNum++;
                    String idStr = StringUtils.isNotNull(id) ? id.toString() : "未知";
                    failureMsg.append("<br/>" + failureNum + "、模式信息 " + idStr + " 已存在");
                }
            } catch (Exception e) {
                failureNum++;
                Long id = model.getId();
                String idStr = StringUtils.isNotNull(id) ? id.toString() : "未知";
                String msg = "<br/>" + failureNum + "、模式信息 " + idStr + " 导入失败：";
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
