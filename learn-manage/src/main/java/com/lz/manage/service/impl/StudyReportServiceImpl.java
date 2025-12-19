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
import com.lz.manage.mapper.StudyReportMapper;
import com.lz.manage.model.domain.StudyReport;
import com.lz.manage.model.dto.studyReport.StudyReportQuery;
import com.lz.manage.model.vo.studyReport.StudyReportVo;
import com.lz.manage.service.IStudyReportService;
import com.lz.system.service.ISysUserService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import javax.validation.Validator;
import java.util.*;
import java.util.stream.Collectors;

/**
 * 学习报告Service业务层处理
 *
 * @author ruoyi
 * @date 2025-12-17
 */
@Service
public class StudyReportServiceImpl extends ServiceImpl<StudyReportMapper, StudyReport> implements IStudyReportService {
    private static final Logger log = LoggerFactory.getLogger(StudyReportServiceImpl.class);

    /**
     * 导入用户数据校验器
     */
    private static Validator validator;

    @Resource
    private ISysUserService sysUserService;
    @Resource
    private StudyReportMapper studyReportMapper;

    {
        validator = SpringUtils.getBean(Validator.class);
    }

    //region mybatis代码

    /**
     * 查询学习报告
     *
     * @param id 学习报告主键
     * @return 学习报告
     */
    @Override
    public StudyReport selectStudyReportById(Long id) {
        return studyReportMapper.selectStudyReportById(id);
    }

    /**
     * 查询学习报告列表
     *
     * @param studyReport 学习报告
     * @return 学习报告
     */
    @DataScope(deptAlias = "tb_study_report", userAlias = "tb_study_report")
    @Override
    public List<StudyReport> selectStudyReportList(StudyReport studyReport) {
        List<StudyReport> studyReports = studyReportMapper.selectStudyReportList(studyReport);
        for (StudyReport info : studyReports) {
             SysUser sysUser = sysUserService.selectUserById(info.getUserId());
            if (StringUtils.isNotNull(sysUser)) {
                info.setUserName(sysUser.getUserName());
            }
        }
        return studyReports;
    }

    /**
     * 新增学习报告
     *
     * @param studyReport 学习报告
     * @return 结果
     */
    @Override
    public int insertStudyReport(StudyReport studyReport) {
        studyReport.setUserId(SecurityUtils.getUserId());
        studyReport.setCreateTime(DateUtils.getNowDate());
        return studyReportMapper.insertStudyReport(studyReport);
    }

    /**
     * 修改学习报告
     *
     * @param studyReport 学习报告
     * @return 结果
     */
    @Override
    public int updateStudyReport(StudyReport studyReport) {
        studyReport.setUpdateTime(DateUtils.getNowDate());
        return studyReportMapper.updateStudyReport(studyReport);
    }

    /**
     * 批量删除学习报告
     *
     * @param ids 需要删除的学习报告主键
     * @return 结果
     */
    @Override
    public int deleteStudyReportByIds(Long[] ids) {
        return studyReportMapper.deleteStudyReportByIds(ids);
    }

    /**
     * 删除学习报告信息
     *
     * @param id 学习报告主键
     * @return 结果
     */
    @Override
    public int deleteStudyReportById(Long id) {
        return studyReportMapper.deleteStudyReportById(id);
    }

    //endregion
    @Override
    public QueryWrapper<StudyReport> getQueryWrapper(StudyReportQuery studyReportQuery) {
        QueryWrapper<StudyReport> queryWrapper = new QueryWrapper<>();
        //如果不使用params可以删除
        Map<String, Object> params = studyReportQuery.getParams();
        if (StringUtils.isNull(params)) {
            params = new HashMap<>();
        }
        Long id = studyReportQuery.getId();
        queryWrapper.eq(StringUtils.isNotNull(id), "id", id);

        String reportType = studyReportQuery.getReportType();
        queryWrapper.like(StringUtils.isNotEmpty(reportType), "report_type", reportType);

        Date createTime = studyReportQuery.getCreateTime();
        queryWrapper.between(StringUtils.isNotNull(params.get("beginCreateTime")) && StringUtils.isNotNull(params.get("endCreateTime")), "create_time", params.get("beginCreateTime"), params.get("endCreateTime"));

        Date updateTime = studyReportQuery.getUpdateTime();
        queryWrapper.between(StringUtils.isNotNull(params.get("beginUpdateTime")) && StringUtils.isNotNull(params.get("endUpdateTime")), "update_time", params.get("beginUpdateTime"), params.get("endUpdateTime"));

        return queryWrapper;
    }

    @Override
    public List<StudyReportVo> convertVoList(List<StudyReport> studyReportList) {
        if (StringUtils.isEmpty(studyReportList)) {
            return Collections.emptyList();
        }
        return studyReportList.stream().map(StudyReportVo::objToVo).collect(Collectors.toList());
    }

    /**
     * 导入学习报告数据
     *
     * @param studyReportList 学习报告数据列表
     * @param isUpdateSupport 是否更新支持，如果已存在，则进行更新数据
     * @param operName        操作用户
     * @return 结果
     */
    @Override
    public String importStudyReportData(List<StudyReport> studyReportList, Boolean isUpdateSupport, String operName) {
        if (StringUtils.isNull(studyReportList) || studyReportList.size() == 0) {
            throw new ServiceException("导入学习报告数据不能为空！");
        }
        int successNum = 0;
        int failureNum = 0;
        StringBuilder successMsg = new StringBuilder();
        StringBuilder failureMsg = new StringBuilder();
        for (StudyReport studyReport : studyReportList) {
            try {
                // 验证是否存在这个学习报告
                Long id = studyReport.getId();
                StudyReport studyReportExist = null;
                if (StringUtils.isNotNull(id)) {
                    studyReportExist = studyReportMapper.selectStudyReportById(id);
                }
                if (StringUtils.isNull(studyReportExist)) {
                    BeanValidators.validateWithException(validator, studyReport);
                    studyReport.setCreateTime(DateUtils.getNowDate());
                    studyReportMapper.insertStudyReport(studyReport);
                    successNum++;
                    String idStr = StringUtils.isNotNull(id) ? id.toString() : "新记录";
                    successMsg.append("<br/>" + successNum + "、学习报告 " + idStr + " 导入成功");
                } else if (isUpdateSupport) {
                    BeanValidators.validateWithException(validator, studyReport);
                    studyReport.setUpdateTime(DateUtils.getNowDate());
                    studyReportMapper.updateStudyReport(studyReport);
                    successNum++;
                    successMsg.append("<br/>" + successNum + "、学习报告 " + id.toString() + " 更新成功");
                } else {
                    failureNum++;
                    String idStr = StringUtils.isNotNull(id) ? id.toString() : "未知";
                    failureMsg.append("<br/>" + failureNum + "、学习报告 " + idStr + " 已存在");
                }
            } catch (Exception e) {
                failureNum++;
                Long id = studyReport.getId();
                String idStr = StringUtils.isNotNull(id) ? id.toString() : "未知";
                String msg = "<br/>" + failureNum + "、学习报告 " + idStr + " 导入失败：";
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
