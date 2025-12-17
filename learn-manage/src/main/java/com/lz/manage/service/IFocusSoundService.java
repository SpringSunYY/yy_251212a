package com.lz.manage.service;

import java.util.List;
import com.lz.manage.model.domain.FocusSound;
import com.lz.manage.model.vo.focusSound.FocusSoundVo;
import com.lz.manage.model.dto.focusSound.FocusSoundQuery;

import com.baomidou.mybatisplus.extension.service.IService;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
/**
 * 专注音效Service接口
 * 
 * @author ruoyi
 * @date 2025-12-17
 */
public interface IFocusSoundService extends IService<FocusSound>
{
    //region mybatis代码
    /**
     * 查询专注音效
     * 
     * @param id 专注音效主键
     * @return 专注音效
     */
    public FocusSound selectFocusSoundById(Long id);

    /**
     * 查询专注音效列表
     * 
     * @param focusSound 专注音效
     * @return 专注音效集合
     */
    public List<FocusSound> selectFocusSoundList(FocusSound focusSound);

    /**
     * 新增专注音效
     * 
     * @param focusSound 专注音效
     * @return 结果
     */
    public int insertFocusSound(FocusSound focusSound);

    /**
     * 修改专注音效
     * 
     * @param focusSound 专注音效
     * @return 结果
     */
    public int updateFocusSound(FocusSound focusSound);

    /**
     * 批量删除专注音效
     * 
     * @param ids 需要删除的专注音效主键集合
     * @return 结果
     */
    public int deleteFocusSoundByIds(Long[] ids);

    /**
     * 删除专注音效信息
     * 
     * @param id 专注音效主键
     * @return 结果
     */
    public int deleteFocusSoundById(Long id);
    //endregion
    /**
     * 获取查询条件
     *
     * @param focusSoundQuery 查询条件对象
     * @return 查询条件
     */
    QueryWrapper<FocusSound> getQueryWrapper(FocusSoundQuery focusSoundQuery);

    /**
     * 转换vo
     *
     * @param focusSoundList FocusSound集合
     * @return FocusSoundVO集合
     */
    List<FocusSoundVo> convertVoList(List<FocusSound> focusSoundList);

    /**
     * 导入专注音效数据
     *
     * @param focusSoundList 专注音效数据列表
     * @param isUpdateSupport 是否更新支持，如果已存在，则进行更新数据
     * @param operName 操作用户
     * @return 结果
     */
    public String importFocusSoundData(List<FocusSound> focusSoundList, Boolean isUpdateSupport, String operName);
}
