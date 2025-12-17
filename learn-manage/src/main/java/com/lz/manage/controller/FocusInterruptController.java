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
import com.lz.manage.model.domain.FocusInterrupt;
import com.lz.manage.model.vo.focusInterrupt.FocusInterruptVo;
import com.lz.manage.model.dto.focusInterrupt.FocusInterruptQuery;
import com.lz.manage.model.dto.focusInterrupt.FocusInterruptInsert;
import com.lz.manage.model.dto.focusInterrupt.FocusInterruptEdit;
import com.lz.manage.service.IFocusInterruptService;
import com.lz.common.utils.poi.ExcelUtil;
import com.lz.common.core.page.TableDataInfo;

/**
 * 干扰屏蔽Controller
 *
 * @author ruoyi
 * @date 2025-12-17
 */
@RestController
@RequestMapping("/manage/focusInterrupt")
public class FocusInterruptController extends BaseController
{
    @Resource
    private IFocusInterruptService focusInterruptService;

    /**
     * 查询干扰屏蔽列表
     */
    @PreAuthorize("@ss.hasPermi('manage:focusInterrupt:list')")
    @GetMapping("/list")
    public TableDataInfo list(FocusInterruptQuery focusInterruptQuery)
    {
        FocusInterrupt focusInterrupt = FocusInterruptQuery.queryToObj(focusInterruptQuery);
        startPage();
        List<FocusInterrupt> list = focusInterruptService.selectFocusInterruptList(focusInterrupt);
        List<FocusInterruptVo> listVo= list.stream().map(FocusInterruptVo::objToVo).collect(Collectors.toList());
        TableDataInfo table = getDataTable(list);
        table.setRows(listVo);
        return table;
    }

    /**
     * 导出干扰屏蔽列表
     */
    @PreAuthorize("@ss.hasPermi('manage:focusInterrupt:export')")
    @Log(title = "干扰屏蔽", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, FocusInterruptQuery focusInterruptQuery)
    {
        FocusInterrupt focusInterrupt = FocusInterruptQuery.queryToObj(focusInterruptQuery);
        List<FocusInterrupt> list = focusInterruptService.selectFocusInterruptList(focusInterrupt);
        ExcelUtil<FocusInterrupt> util = new ExcelUtil<FocusInterrupt>(FocusInterrupt.class);
        util.exportExcel(response, list, "干扰屏蔽数据");
    }

    /**
     * 获取干扰屏蔽详细信息
     */
    @PreAuthorize("@ss.hasPermi('manage:focusInterrupt:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id)
    {
        FocusInterrupt focusInterrupt = focusInterruptService.selectFocusInterruptById(id);
        return success(FocusInterruptVo.objToVo(focusInterrupt));
    }

    /**
     * 新增干扰屏蔽
     */
    @PreAuthorize("@ss.hasPermi('manage:focusInterrupt:add')")
    @Log(title = "干扰屏蔽", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody FocusInterruptInsert focusInterruptInsert)
    {
        FocusInterrupt focusInterrupt = FocusInterruptInsert.insertToObj(focusInterruptInsert);
        return toAjax(focusInterruptService.insertFocusInterrupt(focusInterrupt));
    }

    /**
     * 修改干扰屏蔽
     */
    @PreAuthorize("@ss.hasPermi('manage:focusInterrupt:edit')")
    @Log(title = "干扰屏蔽", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody FocusInterruptEdit focusInterruptEdit)
    {
        FocusInterrupt focusInterrupt = FocusInterruptEdit.editToObj(focusInterruptEdit);
        return toAjax(focusInterruptService.updateFocusInterrupt(focusInterrupt));
    }

    /**
     * 删除干扰屏蔽
     */
    @PreAuthorize("@ss.hasPermi('manage:focusInterrupt:remove')")
    @Log(title = "干扰屏蔽", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        return toAjax(focusInterruptService.deleteFocusInterruptByIds(ids));
    }

    /**
     * 导入干扰屏蔽数据
     */
    @PreAuthorize("@ss.hasPermi('manage:focusInterrupt:import')")
    @Log(title = "干扰屏蔽", businessType = BusinessType.IMPORT)
    @PostMapping("/importData")
    public AjaxResult importData(MultipartFile file, boolean updateSupport) throws Exception
    {
        ExcelUtil<FocusInterrupt> util = new ExcelUtil<FocusInterrupt>(FocusInterrupt.class);
        List<FocusInterrupt> focusInterruptList = util.importExcel(file.getInputStream());
        String operName = getUsername();
        String message = focusInterruptService.importFocusInterruptData(focusInterruptList, updateSupport, operName);
        return success(message);
    }

    /**
     * 下载干扰屏蔽导入模板
     */
    @PostMapping("/importTemplate")
    public void importTemplate(HttpServletResponse response)
    {
        ExcelUtil<FocusInterrupt> util = new ExcelUtil<FocusInterrupt>(FocusInterrupt.class);
        util.importTemplateExcel(response, "干扰屏蔽数据");
    }
}
