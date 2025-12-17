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
import com.lz.manage.model.domain.HabitCheckin;
import com.lz.manage.model.vo.habitCheckin.HabitCheckinVo;
import com.lz.manage.model.dto.habitCheckin.HabitCheckinQuery;
import com.lz.manage.model.dto.habitCheckin.HabitCheckinInsert;
import com.lz.manage.model.dto.habitCheckin.HabitCheckinEdit;
import com.lz.manage.service.IHabitCheckinService;
import com.lz.common.utils.poi.ExcelUtil;
import com.lz.common.core.page.TableDataInfo;

/**
 * 习惯打卡Controller
 *
 * @author ruoyi
 * @date 2025-12-17
 */
@RestController
@RequestMapping("/manage/habitCheckin")
public class HabitCheckinController extends BaseController
{
    @Resource
    private IHabitCheckinService habitCheckinService;

    /**
     * 查询习惯打卡列表
     */
    @PreAuthorize("@ss.hasPermi('manage:habitCheckin:list')")
    @GetMapping("/list")
    public TableDataInfo list(HabitCheckinQuery habitCheckinQuery)
    {
        HabitCheckin habitCheckin = HabitCheckinQuery.queryToObj(habitCheckinQuery);
        startPage();
        List<HabitCheckin> list = habitCheckinService.selectHabitCheckinList(habitCheckin);
        List<HabitCheckinVo> listVo= list.stream().map(HabitCheckinVo::objToVo).collect(Collectors.toList());
        TableDataInfo table = getDataTable(list);
        table.setRows(listVo);
        return table;
    }

    /**
     * 导出习惯打卡列表
     */
    @PreAuthorize("@ss.hasPermi('manage:habitCheckin:export')")
    @Log(title = "习惯打卡", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, HabitCheckinQuery habitCheckinQuery)
    {
        HabitCheckin habitCheckin = HabitCheckinQuery.queryToObj(habitCheckinQuery);
        List<HabitCheckin> list = habitCheckinService.selectHabitCheckinList(habitCheckin);
        ExcelUtil<HabitCheckin> util = new ExcelUtil<HabitCheckin>(HabitCheckin.class);
        util.exportExcel(response, list, "习惯打卡数据");
    }

    /**
     * 获取习惯打卡详细信息
     */
    @PreAuthorize("@ss.hasPermi('manage:habitCheckin:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id)
    {
        HabitCheckin habitCheckin = habitCheckinService.selectHabitCheckinById(id);
        return success(HabitCheckinVo.objToVo(habitCheckin));
    }

    /**
     * 新增习惯打卡
     */
    @PreAuthorize("@ss.hasPermi('manage:habitCheckin:add')")
    @Log(title = "习惯打卡", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody HabitCheckinInsert habitCheckinInsert)
    {
        HabitCheckin habitCheckin = HabitCheckinInsert.insertToObj(habitCheckinInsert);
        return toAjax(habitCheckinService.insertHabitCheckin(habitCheckin));
    }

    /**
     * 修改习惯打卡
     */
    @PreAuthorize("@ss.hasPermi('manage:habitCheckin:edit')")
    @Log(title = "习惯打卡", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody HabitCheckinEdit habitCheckinEdit)
    {
        HabitCheckin habitCheckin = HabitCheckinEdit.editToObj(habitCheckinEdit);
        return toAjax(habitCheckinService.updateHabitCheckin(habitCheckin));
    }

    /**
     * 删除习惯打卡
     */
    @PreAuthorize("@ss.hasPermi('manage:habitCheckin:remove')")
    @Log(title = "习惯打卡", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        return toAjax(habitCheckinService.deleteHabitCheckinByIds(ids));
    }

    /**
     * 导入习惯打卡数据
     */
    @PreAuthorize("@ss.hasPermi('manage:habitCheckin:import')")
    @Log(title = "习惯打卡", businessType = BusinessType.IMPORT)
    @PostMapping("/importData")
    public AjaxResult importData(MultipartFile file, boolean updateSupport) throws Exception
    {
        ExcelUtil<HabitCheckin> util = new ExcelUtil<HabitCheckin>(HabitCheckin.class);
        List<HabitCheckin> habitCheckinList = util.importExcel(file.getInputStream());
        String operName = getUsername();
        String message = habitCheckinService.importHabitCheckinData(habitCheckinList, updateSupport, operName);
        return success(message);
    }

    /**
     * 下载习惯打卡导入模板
     */
    @PostMapping("/importTemplate")
    public void importTemplate(HttpServletResponse response)
    {
        ExcelUtil<HabitCheckin> util = new ExcelUtil<HabitCheckin>(HabitCheckin.class);
        util.importTemplateExcel(response, "习惯打卡数据");
    }
}
