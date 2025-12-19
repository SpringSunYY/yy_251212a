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
import com.lz.manage.model.domain.FocusSession;
import com.lz.manage.model.vo.focusSession.FocusSessionVo;
import com.lz.manage.model.dto.focusSession.FocusSessionQuery;
import com.lz.manage.model.dto.focusSession.FocusSessionInsert;
import com.lz.manage.model.dto.focusSession.FocusSessionEdit;
import com.lz.manage.service.IFocusSessionService;
import com.lz.common.utils.poi.ExcelUtil;
import com.lz.common.core.page.TableDataInfo;

/**
 * 专注记录Controller
 *
 * @author ruoyi
 * @date 2025-12-17
 */
@RestController
@RequestMapping("/manage/focusSession")
public class FocusSessionController extends BaseController
{
    @Resource
    private IFocusSessionService focusSessionService;

    /**
     * 查询专注记录列表
     */
    @PreAuthorize("@ss.hasPermi('manage:focusSession:list')")
    @GetMapping("/list")
    public TableDataInfo list(FocusSessionQuery focusSessionQuery)
    {
        FocusSession focusSession = FocusSessionQuery.queryToObj(focusSessionQuery);
        startPage();
        List<FocusSession> list = focusSessionService.selectFocusSessionList(focusSession);
        List<FocusSessionVo> listVo= list.stream().map(FocusSessionVo::objToVo).collect(Collectors.toList());
        TableDataInfo table = getDataTable(list);
        table.setRows(listVo);
        return table;
    }

    /**
     * 统计
     */
    @PreAuthorize("@ss.hasPermi('manage:focusSession:list')")
    @GetMapping("/statistics")
    public AjaxResult statistics(){
        return success(focusSessionService.statistics());
    }

    /**
     * 导出专注记录列表
     */
    @PreAuthorize("@ss.hasPermi('manage:focusSession:export')")
    @Log(title = "专注记录", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, FocusSessionQuery focusSessionQuery)
    {
        FocusSession focusSession = FocusSessionQuery.queryToObj(focusSessionQuery);
        List<FocusSession> list = focusSessionService.selectFocusSessionList(focusSession);
        ExcelUtil<FocusSession> util = new ExcelUtil<FocusSession>(FocusSession.class);
        util.exportExcel(response, list, "专注记录数据");
    }

    /**
     * 获取专注记录详细信息
     */
    @PreAuthorize("@ss.hasPermi('manage:focusSession:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id)
    {
        FocusSession focusSession = focusSessionService.selectFocusSessionById(id);
        return success(FocusSessionVo.objToVo(focusSession));
    }

    /**
     * 新增专注记录
     */
    @PreAuthorize("@ss.hasPermi('manage:focusSession:add')")
    @Log(title = "专注记录", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody FocusSessionInsert focusSessionInsert)
    {
        FocusSession focusSession = FocusSessionInsert.insertToObj(focusSessionInsert);
        return toAjax(focusSessionService.insertFocusSession(focusSession));
    }

    /**
     * 修改专注记录
     */
    @PreAuthorize("@ss.hasPermi('manage:focusSession:edit')")
    @Log(title = "专注记录", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody FocusSessionEdit focusSessionEdit)
    {
        FocusSession focusSession = FocusSessionEdit.editToObj(focusSessionEdit);
        return toAjax(focusSessionService.updateFocusSession(focusSession));
    }

    /**
     * 删除专注记录
     */
    @PreAuthorize("@ss.hasPermi('manage:focusSession:remove')")
    @Log(title = "专注记录", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        return toAjax(focusSessionService.deleteFocusSessionByIds(ids));
    }

    /**
     * 导入专注记录数据
     */
    @PreAuthorize("@ss.hasPermi('manage:focusSession:import')")
    @Log(title = "专注记录", businessType = BusinessType.IMPORT)
    @PostMapping("/importData")
    public AjaxResult importData(MultipartFile file, boolean updateSupport) throws Exception
    {
        ExcelUtil<FocusSession> util = new ExcelUtil<FocusSession>(FocusSession.class);
        List<FocusSession> focusSessionList = util.importExcel(file.getInputStream());
        String operName = getUsername();
        String message = focusSessionService.importFocusSessionData(focusSessionList, updateSupport, operName);
        return success(message);
    }

    /**
     * 下载专注记录导入模板
     */
    @PostMapping("/importTemplate")
    public void importTemplate(HttpServletResponse response)
    {
        ExcelUtil<FocusSession> util = new ExcelUtil<FocusSession>(FocusSession.class);
        util.importTemplateExcel(response, "专注记录数据");
    }
}
