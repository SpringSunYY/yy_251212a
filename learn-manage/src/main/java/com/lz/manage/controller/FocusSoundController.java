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
import com.lz.manage.model.domain.FocusSound;
import com.lz.manage.model.vo.focusSound.FocusSoundVo;
import com.lz.manage.model.dto.focusSound.FocusSoundQuery;
import com.lz.manage.model.dto.focusSound.FocusSoundInsert;
import com.lz.manage.model.dto.focusSound.FocusSoundEdit;
import com.lz.manage.service.IFocusSoundService;
import com.lz.common.utils.poi.ExcelUtil;
import com.lz.common.core.page.TableDataInfo;

/**
 * 专注音效Controller
 *
 * @author ruoyi
 * @date 2025-12-17
 */
@RestController
@RequestMapping("/manage/focusSound")
public class FocusSoundController extends BaseController
{
    @Resource
    private IFocusSoundService focusSoundService;

    /**
     * 查询专注音效列表
     */
    @PreAuthorize("@ss.hasPermi('manage:focusSound:list')")
    @GetMapping("/list")
    public TableDataInfo list(FocusSoundQuery focusSoundQuery)
    {
        FocusSound focusSound = FocusSoundQuery.queryToObj(focusSoundQuery);
        startPage();
        List<FocusSound> list = focusSoundService.selectFocusSoundList(focusSound);
        List<FocusSoundVo> listVo= list.stream().map(FocusSoundVo::objToVo).collect(Collectors.toList());
        TableDataInfo table = getDataTable(list);
        table.setRows(listVo);
        return table;
    }

    /**
     * 导出专注音效列表
     */
    @PreAuthorize("@ss.hasPermi('manage:focusSound:export')")
    @Log(title = "专注音效", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, FocusSoundQuery focusSoundQuery)
    {
        FocusSound focusSound = FocusSoundQuery.queryToObj(focusSoundQuery);
        List<FocusSound> list = focusSoundService.selectFocusSoundList(focusSound);
        ExcelUtil<FocusSound> util = new ExcelUtil<FocusSound>(FocusSound.class);
        util.exportExcel(response, list, "专注音效数据");
    }

    /**
     * 获取专注音效详细信息
     */
    @PreAuthorize("@ss.hasPermi('manage:focusSound:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id)
    {
        FocusSound focusSound = focusSoundService.selectFocusSoundById(id);
        return success(FocusSoundVo.objToVo(focusSound));
    }

    /**
     * 新增专注音效
     */
    @PreAuthorize("@ss.hasPermi('manage:focusSound:add')")
    @Log(title = "专注音效", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody FocusSoundInsert focusSoundInsert)
    {
        FocusSound focusSound = FocusSoundInsert.insertToObj(focusSoundInsert);
        return toAjax(focusSoundService.insertFocusSound(focusSound));
    }

    /**
     * 修改专注音效
     */
    @PreAuthorize("@ss.hasPermi('manage:focusSound:edit')")
    @Log(title = "专注音效", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody FocusSoundEdit focusSoundEdit)
    {
        FocusSound focusSound = FocusSoundEdit.editToObj(focusSoundEdit);
        return toAjax(focusSoundService.updateFocusSound(focusSound));
    }

    /**
     * 删除专注音效
     */
    @PreAuthorize("@ss.hasPermi('manage:focusSound:remove')")
    @Log(title = "专注音效", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        return toAjax(focusSoundService.deleteFocusSoundByIds(ids));
    }

    /**
     * 导入专注音效数据
     */
    @PreAuthorize("@ss.hasPermi('manage:focusSound:import')")
    @Log(title = "专注音效", businessType = BusinessType.IMPORT)
    @PostMapping("/importData")
    public AjaxResult importData(MultipartFile file, boolean updateSupport) throws Exception
    {
        ExcelUtil<FocusSound> util = new ExcelUtil<FocusSound>(FocusSound.class);
        List<FocusSound> focusSoundList = util.importExcel(file.getInputStream());
        String operName = getUsername();
        String message = focusSoundService.importFocusSoundData(focusSoundList, updateSupport, operName);
        return success(message);
    }

    /**
     * 下载专注音效导入模板
     */
    @PostMapping("/importTemplate")
    public void importTemplate(HttpServletResponse response)
    {
        ExcelUtil<FocusSound> util = new ExcelUtil<FocusSound>(FocusSound.class);
        util.importTemplateExcel(response, "专注音效数据");
    }
}
