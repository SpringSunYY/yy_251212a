package com.lz.manage.mapper;

import java.util.List;
import com.lz.manage.model.domain.Model;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;

/**
 * 模式信息Mapper接口
 * 
 * @author ruoyi
 * @date 2025-12-21
 */
public interface ModelMapper extends BaseMapper<Model>
{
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
     * 删除模式信息
     * 
     * @param id 模式信息主键
     * @return 结果
     */
    public int deleteModelById(Long id);

    /**
     * 批量删除模式信息
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteModelByIds(Long[] ids);
}
