package com.lz.manage.service;

import java.util.List;
import com.lz.manage.model.domain.StudyReport;
import com.lz.manage.model.vo.studyReport.StudyReportVo;
import com.lz.manage.model.dto.studyReport.StudyReportQuery;

import com.baomidou.mybatisplus.extension.service.IService;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
/**
 * 学习报告Service接口
 * 
 * @author ruoyi
 * @date 2025-12-17
 */
public interface IStudyReportService extends IService<StudyReport>
{
    //region mybatis代码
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
     * 批量删除学习报告
     * 
     * @param ids 需要删除的学习报告主键集合
     * @return 结果
     */
    public int deleteStudyReportByIds(Long[] ids);

    /**
     * 删除学习报告信息
     * 
     * @param id 学习报告主键
     * @return 结果
     */
    public int deleteStudyReportById(Long id);
    //endregion
    /**
     * 获取查询条件
     *
     * @param studyReportQuery 查询条件对象
     * @return 查询条件
     */
    QueryWrapper<StudyReport> getQueryWrapper(StudyReportQuery studyReportQuery);

    /**
     * 转换vo
     *
     * @param studyReportList StudyReport集合
     * @return StudyReportVO集合
     */
    List<StudyReportVo> convertVoList(List<StudyReport> studyReportList);

    /**
     * 导入学习报告数据
     *
     * @param studyReportList 学习报告数据列表
     * @param isUpdateSupport 是否更新支持，如果已存在，则进行更新数据
     * @param operName 操作用户
     * @return 结果
     */
    public String importStudyReportData(List<StudyReport> studyReportList, Boolean isUpdateSupport, String operName);
}
