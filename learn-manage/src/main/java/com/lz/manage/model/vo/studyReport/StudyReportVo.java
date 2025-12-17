package com.lz.manage.model.vo.studyReport;

import java.io.Serializable;
import java.util.Date;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;
import com.lz.common.annotation.Excel;
import org.springframework.beans.BeanUtils;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.lz.manage.model.domain.StudyReport;
/**
 * 学习报告Vo对象 tb_study_report
 *
 * @author ruoyi
 * @date 2025-12-17
 */
@Data
public class StudyReportVo implements Serializable
{
    private static final long serialVersionUID = 1L;

    /** 报告编号 */
    private Long id;

    /** 用户编号 */
    private Long userId;

    /** 报告类型（周/月） */
    private String reportType;

    /** 报告内容 */
    private String content;

    /** 评价 */
    private String evaluate;

    /** 创建时间 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    private Date createTime;

    /** 更新时间 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    private Date updateTime;


     /**
     * 对象转封装类
     *
     * @param studyReport StudyReport实体对象
     * @return StudyReportVo
     */
    public static StudyReportVo objToVo(StudyReport studyReport) {
        if (studyReport == null) {
            return null;
        }
        StudyReportVo studyReportVo = new StudyReportVo();
        BeanUtils.copyProperties(studyReport, studyReportVo);
        return studyReportVo;
    }
}
