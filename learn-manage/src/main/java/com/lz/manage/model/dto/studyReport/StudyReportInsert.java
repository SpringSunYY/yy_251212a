package com.lz.manage.model.dto.studyReport;

import java.io.Serializable;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;
import org.springframework.beans.BeanUtils;
import com.lz.manage.model.domain.StudyReport;
/**
 * 学习报告Vo对象 tb_study_report
 *
 * @author ruoyi
 * @date 2025-12-17
 */
@Data
public class StudyReportInsert implements Serializable
{
    private static final long serialVersionUID = 1L;

    /** 用户编号 */
    private Long userId;

    /** 报告类型（周/月） */
    private String reportType;

    /** 报告内容 */
    private String content;

    /** 评价 */
    private String evaluate;

    /**
     * 对象转封装类
     *
     * @param studyReportInsert 插入对象
     * @return StudyReportInsert
     */
    public static StudyReport insertToObj(StudyReportInsert studyReportInsert) {
        if (studyReportInsert == null) {
            return null;
        }
        StudyReport studyReport = new StudyReport();
        BeanUtils.copyProperties(studyReportInsert, studyReport);
        return studyReport;
    }
}
