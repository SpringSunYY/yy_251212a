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
import com.lz.manage.model.domain.Synchronous;
import com.lz.manage.model.vo.synchronous.SynchronousVo;
import com.lz.manage.model.dto.synchronous.SynchronousQuery;
import com.lz.manage.model.dto.synchronous.SynchronousInsert;
import com.lz.manage.model.dto.synchronous.SynchronousEdit;
import com.lz.manage.service.ISynchronousService;
import com.lz.common.utils.poi.ExcelUtil;
import com.lz.common.core.page.TableDataInfo;

/**
 * 同步信息Controller
 *
 * @author ruoyi
 * @date 2025-12-21
 */
@RestController
@RequestMapping("/manage/synchronous")
public class SynchronousController extends BaseController
{
    @Resource
    private ISynchronousService synchronousService;

    /**
     * 查询同步信息列表
     */
    @PreAuthorize("@ss.hasPermi('manage:synchronous:list')")
    @GetMapping("/list")
    public TableDataInfo list(SynchronousQuery synchronousQuery)
    {
        Synchronous synchronous = SynchronousQuery.queryToObj(synchronousQuery);
        startPage();
        List<Synchronous> list = synchronousService.selectSynchronousList(synchronous);
        List<SynchronousVo> listVo= list.stream().map(SynchronousVo::objToVo).collect(Collectors.toList());
        TableDataInfo table = getDataTable(list);
        table.setRows(listVo);
        return table;
    }

    /**
     * 导出同步信息列表
     */
    @PreAuthorize("@ss.hasPermi('manage:synchronous:export')")
    @Log(title = "同步信息", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, SynchronousQuery synchronousQuery)
    {
        Synchronous synchronous = SynchronousQuery.queryToObj(synchronousQuery);
        List<Synchronous> list = synchronousService.selectSynchronousList(synchronous);
        ExcelUtil<Synchronous> util = new ExcelUtil<Synchronous>(Synchronous.class);
        util.exportExcel(response, list, "同步信息数据");
    }

    /**
     * 获取同步信息详细信息
     */
    @PreAuthorize("@ss.hasPermi('manage:synchronous:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id)
    {
        Synchronous synchronous = synchronousService.selectSynchronousById(id);
        return success(SynchronousVo.objToVo(synchronous));
    }

    /**
     * 新增同步信息
     */
    @PreAuthorize("@ss.hasPermi('manage:synchronous:add')")
    @Log(title = "同步信息", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody SynchronousInsert synchronousInsert)
    {
        Synchronous synchronous = SynchronousInsert.insertToObj(synchronousInsert);
        return toAjax(synchronousService.insertSynchronous(synchronous));
    }

    /**
     * 修改同步信息
     */
    @PreAuthorize("@ss.hasPermi('manage:synchronous:edit')")
    @Log(title = "同步信息", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody SynchronousEdit synchronousEdit)
    {
        Synchronous synchronous = SynchronousEdit.editToObj(synchronousEdit);
        return toAjax(synchronousService.updateSynchronous(synchronous));
    }

    /**
     * 删除同步信息
     */
    @PreAuthorize("@ss.hasPermi('manage:synchronous:remove')")
    @Log(title = "同步信息", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        return toAjax(synchronousService.deleteSynchronousByIds(ids));
    }

    /**
     * 导入同步信息数据
     */
    @PreAuthorize("@ss.hasPermi('manage:synchronous:import')")
    @Log(title = "同步信息", businessType = BusinessType.IMPORT)
    @PostMapping("/importData")
    public AjaxResult importData(MultipartFile file, boolean updateSupport) throws Exception
    {
        ExcelUtil<Synchronous> util = new ExcelUtil<Synchronous>(Synchronous.class);
        List<Synchronous> synchronousList = util.importExcel(file.getInputStream());
        String operName = getUsername();
        String message = synchronousService.importSynchronousData(synchronousList, updateSupport, operName);
        return success(message);
    }

    /**
     * 下载同步信息导入模板
     */
    @PostMapping("/importTemplate")
    public void importTemplate(HttpServletResponse response)
    {
        ExcelUtil<Synchronous> util = new ExcelUtil<Synchronous>(Synchronous.class);
        util.importTemplateExcel(response, "同步信息数据");
    }
}
