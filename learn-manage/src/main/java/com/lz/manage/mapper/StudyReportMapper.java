package com.lz.manage.mapper;

import java.util.List;
import com.lz.manage.model.domain.StudyReport;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;

/**
 * 学习报告Mapper接口
 * 
 * @author ruoyi
 * @date 2025-12-17
 */
public interface StudyReportMapper extends BaseMapper<StudyReport>
{
    /**
     * 查询学习报告
     * 
     * @param id 学习报告主键
     * @return 学习报告
     */
    public StudyReport selectStudyReportById(Long id);

    /**
     * 查询学习报告列表
     * 
     * @param studyReport 学习报告
     * @return 学习报告集合
     */
    public List<StudyReport> selectStudyReportList(StudyReport studyReport);

    /**
     * 新增学习报告
     * 
     * @param studyReport 学习报告
     * @return 结果
     */
    public int insertStudyReport(StudyReport studyReport);

    /**
     * 修改学习报告
     * 
     * @param studyReport 学习报告
     * @return 结果
     */
    public int updateStudyReport(StudyReport studyReport);

    /**
     * 删除学习报告
     * 
     * @param id 学习报告主键
     * @return 结果
     */
    public int deleteStudyReportById(Long id);

    /**
     * 批量删除学习报告
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteStudyReportByIds(Long[] ids);
}
