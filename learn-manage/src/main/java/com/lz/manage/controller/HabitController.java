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
import com.lz.manage.model.domain.Habit;
import com.lz.manage.model.vo.habit.HabitVo;
import com.lz.manage.model.dto.habit.HabitQuery;
import com.lz.manage.model.dto.habit.HabitInsert;
import com.lz.manage.model.dto.habit.HabitEdit;
import com.lz.manage.service.IHabitService;
import com.lz.common.utils.poi.ExcelUtil;
import com.lz.common.core.page.TableDataInfo;

/**
 * 习惯Controller
 *
 * @author ruoyi
 * @date 2025-12-17
 */
@RestController
@RequestMapping("/manage/habit")
public class HabitController extends BaseController
{
    @Resource
    private IHabitService habitService;

    /**
     * 查询习惯列表
     */
    @PreAuthorize("@ss.hasPermi('manage:habit:list')")
    @GetMapping("/list")
    public TableDataInfo list(HabitQuery habitQuery)
    {
        Habit habit = HabitQuery.queryToObj(habitQuery);
        startPage();
        List<Habit> list = habitService.selectHabitList(habit);
        List<HabitVo> listVo= list.stream().map(HabitVo::objToVo).collect(Collectors.toList());
        TableDataInfo table = getDataTable(list);
        table.setRows(listVo);
        return table;
    }

    /**
     * 导出习惯列表
     */
    @PreAuthorize("@ss.hasPermi('manage:habit:export')")
    @Log(title = "习惯", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, HabitQuery habitQuery)
    {
        Habit habit = HabitQuery.queryToObj(habitQuery);
        List<Habit> list = habitService.selectHabitList(habit);
        ExcelUtil<Habit> util = new ExcelUtil<Habit>(Habit.class);
        util.exportExcel(response, list, "习惯数据");
    }

    /**
     * 获取习惯详细信息
     */
    @PreAuthorize("@ss.hasPermi('manage:habit:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id)
    {
        Habit habit = habitService.selectHabitById(id);
        return success(HabitVo.objToVo(habit));
    }

    /**
     * 新增习惯
     */
    @PreAuthorize("@ss.hasPermi('manage:habit:add')")
    @Log(title = "习惯", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody HabitInsert habitInsert)
    {
        Habit habit = HabitInsert.insertToObj(habitInsert);
        return toAjax(habitService.insertHabit(habit));
    }

    /**
     * 修改习惯
     */
    @PreAuthorize("@ss.hasPermi('manage:habit:edit')")
    @Log(title = "习惯", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody HabitEdit habitEdit)
    {
        Habit habit = HabitEdit.editToObj(habitEdit);
        return toAjax(habitService.updateHabit(habit));
    }

    /**
     * 删除习惯
     */
    @PreAuthorize("@ss.hasPermi('manage:habit:remove')")
    @Log(title = "习惯", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        return toAjax(habitService.deleteHabitByIds(ids));
    }

    /**
     * 导入习惯数据
     */
    @PreAuthorize("@ss.hasPermi('manage:habit:import')")
    @Log(title = "习惯", businessType = BusinessType.IMPORT)
    @PostMapping("/importData")
    public AjaxResult importData(MultipartFile file, boolean updateSupport) throws Exception
    {
        ExcelUtil<Habit> util = new ExcelUtil<Habit>(Habit.class);
        List<Habit> habitList = util.importExcel(file.getInputStream());
        String operName = getUsername();
        String message = habitService.importHabitData(habitList, updateSupport, operName);
        return success(message);
    }

    /**
     * 下载习惯导入模板
     */
    @PostMapping("/importTemplate")
    public void importTemplate(HttpServletResponse response)
    {
        ExcelUtil<Habit> util = new ExcelUtil<Habit>(Habit.class);
        util.importTemplateExcel(response, "习惯数据");
    }
}
