package com.lz.manage.mapper;

import java.util.List;
import com.lz.manage.model.domain.FocusInterrupt;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.lz.manage.model.statistics.po.StatisticsPo;
import org.apache.ibatis.annotations.Param;

/**
 * 干扰屏蔽Mapper接口
 *
 * @author ruoyi
 * @date 2025-12-17
 */
public interface FocusInterruptMapper extends BaseMapper<FocusInterrupt>
{
    /**
     * 查询干扰屏蔽
     *
     * @param id 干扰屏蔽主键
     * @return 干扰屏蔽
     */
    public FocusInterrupt selectFocusInterruptById(Long id);

    /**
     * 查询干扰屏蔽列表
     *
     * @param focusInterrupt 干扰屏蔽
     * @return 干扰屏蔽集合
     */
    public List<FocusInterrupt> selectFocusInterruptList(FocusInterrupt focusInterrupt);

    /**
     * 新增干扰屏蔽
     *
     * @param focusInterrupt 干扰屏蔽
     * @return 结果
     */
    public int insertFocusInterrupt(FocusInterrupt focusInterrupt);

    /**
     * 修改干扰屏蔽
     *
     * @param focusInterrupt 干扰屏蔽
     * @return 结果
     */
    public int updateFocusInterrupt(FocusInterrupt focusInterrupt);

    /**
     * 删除干扰屏蔽
     *
     * @param id 干扰屏蔽主键
     * @return 结果
     */
    public int deleteFocusInterruptById(Long id);

    /**
     * 批量删除干扰屏蔽
     *
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteFocusInterruptByIds(Long[] ids);

    List<StatisticsPo> statistics(@Param("userId") Long userId);
}
