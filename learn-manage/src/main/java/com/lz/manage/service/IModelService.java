package com.lz.manage.service;

import java.util.List;
import com.lz.manage.model.domain.Model;
import com.lz.manage.model.vo.model.ModelVo;
import com.lz.manage.model.dto.model.ModelQuery;

import com.baomidou.mybatisplus.extension.service.IService;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
/**
 * 模式信息Service接口
 * 
 * @author ruoyi
 * @date 2025-12-21
 */
public interface IModelService extends IService<Model>
{
    //region mybatis代码
    /**
     * 查询模式信息
     * 
     * @param id 模式信息主键
     * @return 模式信息
     */
    public Model selectModelById(Long id);

    /**
     * 查询模式信息列表
     * 
     * @param model 模式信息
     * @return 模式信息集合
     */
    public List<Model> selectModelList(Model model);

    /**
     * 新增模式信息
     * 
     * @param model 模式信息
     * @return 结果
     */
    public int insertModel(Model model);

    /**
     * 修改模式信息
     * 
     * @param model 模式信息
     * @return 结果
     */
    public int updateModel(Model model);

    /**
     * 批量删除模式信息
     * 
     * @param ids 需要删除的模式信息主键集合
     * @return 结果
     */
    public int deleteModelByIds(Long[] ids);

    /**
     * 删除模式信息信息
     * 
     * @param id 模式信息主键
     * @return 结果
     */
    public int deleteModelById(Long id);
    //endregion
    /**
     * 获取查询条件
     *
     * @param modelQuery 查询条件对象
     * @return 查询条件
     */
    QueryWrapper<Model> getQueryWrapper(ModelQuery modelQuery);

    /**
     * 转换vo
     *
     * @param modelList Model集合
     * @return ModelVO集合
     */
    List<ModelVo> convertVoList(List<Model> modelList);

    /**
     * 导入模式信息数据
     *
     * @param modelList 模式信息数据列表
     * @param isUpdateSupport 是否更新支持，如果已存在，则进行更新数据
     * @param operName 操作用户
     * @return 结果
     */
    public String importModelData(List<Model> modelList, Boolean isUpdateSupport, String operName);
}
