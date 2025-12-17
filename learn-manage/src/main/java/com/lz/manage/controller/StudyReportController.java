package com.lz.manage.controller;

import java.util.List;
import java.util.stream.Collectors;
import javax.servlet.http.HttpServletResponse;
import org.springframework.security.access.prepost.PreAuthorize;
import javax.annotation.Resource;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;
import com.lz.common.annotation.Log;
import com.lz.common.core.controller.BaseController;
import com.lz.common.core.domain.AjaxResult;
import com.lz.common.enums.BusinessType;
import com.lz.manage.model.domain.StudyReport;
import com.lz.manage.model.vo.studyReport.StudyReportVo;
import com.lz.manage.model.dto.studyReport.StudyReportQuery;
import com.lz.manage.model.dto.studyReport.StudyReportInsert;
import com.lz.manage.model.dto.studyReport.StudyReportEdit;
import com.lz.manage.service.IStudyReportService;
import com.lz.common.utils.poi.ExcelUtil;
import com.lz.common.core.page.TableDataInfo;

/**
 * 学习报告Controller
 *
 * @author ruoyi
 * @date 2025-12-17
 */
@RestController
@RequestMapping("/manage/studyReport")
public class StudyReportController extends BaseController
{
    @Resource
    private IStudyReportService studyReportService;

    /**
     * 查询学习报告列表
     */
    @PreAuthorize("@ss.hasPermi('manage:studyReport:list')")
    @GetMapping("/list")
    public TableDataInfo list(StudyReportQuery studyReportQuery)
    {
        StudyReport studyReport = StudyReportQuery.queryToObj(studyReportQuery);
        startPage();
        List<StudyReport> list = studyReportService.selectStudyReportList(studyReport);
        List<StudyReportVo> listVo= list.stream().map(StudyReportVo::objToVo).collect(Collectors.toList());
        TableDataInfo table = getDataTable(list);
        table.setRows(listVo);
        return table;
    }

    /**
     * 导出学习报告列表
     */
    @PreAuthorize("@ss.hasPermi('manage:studyReport:export')")
    @Log(title = "学习报告", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, StudyReportQuery studyReportQuery)
    {
        StudyReport studyReport = StudyReportQuery.queryToObj(studyReportQuery);
        List<StudyReport> list = studyReportService.selectStudyReportList(studyReport);
        ExcelUtil<StudyReport> util = new ExcelUtil<StudyReport>(StudyReport.class);
        util.exportExcel(response, list, "学习报告数据");
    }

    /**
     * 获取学习报告详细信息
     */
    @PreAuthorize("@ss.hasPermi('manage:studyReport:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id)
    {
        StudyReport studyReport = studyReportService.selectStudyReportById(id);
        return success(StudyReportVo.objToVo(studyReport));
    }

    /**
     * 新增学习报告
     */
    @PreAuthorize("@ss.hasPermi('manage:studyReport:add')")
    @Log(title = "学习报告", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody StudyReportInsert studyReportInsert)
    {
        StudyReport studyReport = StudyReportInsert.insertToObj(studyReportInsert);
        return toAjax(studyReportService.insertStudyReport(studyReport));
    }

    /**
     * 修改学习报告
     */
    @PreAuthorize("@ss.hasPermi('manage:studyReport:edit')")
    @Log(title = "学习报告", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody StudyReportEdit studyReportEdit)
    {
        StudyReport studyReport = StudyReportEdit.editToObj(studyReportEdit);
        return toAjax(studyReportService.updateStudyReport(studyReport));
    }

    /**
     * 删除学习报告
     */
    @PreAuthorize("@ss.hasPermi('manage:studyReport:remove')")
    @Log(title = "学习报告", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        return toAjax(studyReportService.deleteStudyReportByIds(ids));
    }

    /**
     * 导入学习报告数据
     */
    @PreAuthorize("@ss.hasPermi('manage:studyReport:import')")
    @Log(title = "学习报告", businessType = BusinessType.IMPORT)
    @PostMapping("/importData")
    public AjaxResult importData(MultipartFile file, boolean updateSupport) throws Exception
    {
        ExcelUtil<StudyReport> util = new ExcelUtil<StudyReport>(StudyReport.class);
        List<StudyReport> studyReportList = util.importExcel(file.getInputStream());
        String operName = getUsername();
        String message = studyReportService.importStudyReportData(studyReportList, updateSupport, operName);
        return success(message);
    }

    /**
     * 下载学习报告导入模板
     */
    @PostMapping("/importTemplate")
    public void importTemplate(HttpServletResponse response)
    {
        ExcelUtil<StudyReport> util = new ExcelUtil<StudyReport>(StudyReport.class);
        util.importTemplateExcel(response, "学习报告数据");
    }
}
