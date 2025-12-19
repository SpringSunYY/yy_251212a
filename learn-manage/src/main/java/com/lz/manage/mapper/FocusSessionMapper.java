package com.lz.manage.mapper;

import java.util.List;
import com.lz.manage.model.domain.FocusSession;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.lz.manage.model.statistics.po.StatisticsPo;
import org.apache.ibatis.annotations.Param;

/**
 * 专注记录Mapper接口
 *
 * @author ruoyi
 * @date 2025-12-17
 */
public interface FocusSessionMapper extends BaseMapper<FocusSession>
{
    /**
     * 查询专注记录
     *
     * @param id 专注记录主键
     * @return 专注记录
     */
    public FocusSession selectFocusSessionById(Long id);

    /**
     * 查询专注记录列表
     *
     * @param focusSession 专注记录
     * @return 专注记录集合
     */
    public List<FocusSession> selectFocusSessionList(FocusSession focusSession);

    /**
     * 新增专注记录
     *
     * @param focusSession 专注记录
     * @return 结果
     */
    public int insertFocusSession(FocusSession focusSession);

    /**
     * 修改专注记录
     *
     * @param focusSession 专注记录
     * @return 结果
     */
    public int updateFocusSession(FocusSession focusSession);

    /**
     * 删除专注记录
     *
     * @param id 专注记录主键
     * @return 结果
     */
    public int deleteFocusSessionById(Long id);

    /**
     * 批量删除专注记录
     *
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteFocusSessionByIds(Long[] ids);

    List<StatisticsPo> statistics(@Param("userId") Long userId);
}
