package com.lz.manage.model.dto.studyReport;

import java.util.Map;
import java.io.Serializable;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonInclude;
import org.springframework.beans.BeanUtils;
import com.baomidou.mybatisplus.annotation.TableField;
import com.lz.manage.model.domain.StudyReport;
/**
 * 学习报告Query对象 tb_study_report
 *
 * @author ruoyi
 * @date 2025-12-17
 */
@Data
public class StudyReportQuery implements Serializable
{
    private static final long serialVersionUID = 1L;

    /** 报告编号 */
    private Long id;

    /** 报告类型（周/月） */
    private String reportType;

    /** 创建时间 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    private Date createTime;

    /** 更新时间 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    private Date updateTime;

    /** 请求参数 */
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    @TableField(exist = false)
    private Map<String, Object> params;

    /**
     * 对象转封装类
     *
     * @param studyReportQuery 查询对象
     * @return StudyReport
     */
    public static StudyReport queryToObj(StudyReportQuery studyReportQuery) {
        if (studyReportQuery == null) {
            return null;
        }
        StudyReport studyReport = new StudyReport();
        BeanUtils.copyProperties(studyReportQuery, studyReport);
        return studyReport;
    }
}
