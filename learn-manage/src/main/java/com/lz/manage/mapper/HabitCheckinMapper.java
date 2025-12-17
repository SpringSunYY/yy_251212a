package com.lz.manage.mapper;

import java.util.List;
import com.lz.manage.model.domain.HabitCheckin;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;

/**
 * 习惯打卡Mapper接口
 * 
 * @author ruoyi
 * @date 2025-12-17
 */
public interface HabitCheckinMapper extends BaseMapper<HabitCheckin>
{
    /**
     * 查询习惯打卡
     * 
     * @param id 习惯打卡主键
     * @return 习惯打卡
     */
    public HabitCheckin selectHabitCheckinById(Long id);

    /**
     * 查询习惯打卡列表
     * 
     * @param habitCheckin 习惯打卡
     * @return 习惯打卡集合
     */
    public List<HabitCheckin> selectHabitCheckinList(HabitCheckin habitCheckin);

    /**
     * 新增习惯打卡
     * 
     * @param habitCheckin 习惯打卡
     * @return 结果
     */
    public int insertHabitCheckin(HabitCheckin habitCheckin);

    /**
     * 修改习惯打卡
     * 
     * @param habitCheckin 习惯打卡
     * @return 结果
     */
    public int updateHabitCheckin(HabitCheckin habitCheckin);

    /**
     * 删除习惯打卡
     * 
     * @param id 习惯打卡主键
     * @return 结果
     */
    public int deleteHabitCheckinById(Long id);

    /**
     * 批量删除习惯打卡
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteHabitCheckinByIds(Long[] ids);
}
