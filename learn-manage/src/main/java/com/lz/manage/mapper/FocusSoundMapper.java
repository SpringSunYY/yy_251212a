package com.lz.manage.mapper;

import java.util.List;
import com.lz.manage.model.domain.FocusSound;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;

/**
 * 专注音效Mapper接口
 * 
 * @author ruoyi
 * @date 2025-12-17
 */
public interface FocusSoundMapper extends BaseMapper<FocusSound>
{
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
     * 删除专注音效
     * 
     * @param id 专注音效主键
     * @return 结果
     */
    public int deleteFocusSoundById(Long id);

    /**
     * 批量删除专注音效
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteFocusSoundByIds(Long[] ids);
}
