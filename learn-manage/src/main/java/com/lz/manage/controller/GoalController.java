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
import com.lz.manage.model.domain.Goal;
import com.lz.manage.model.vo.goal.GoalVo;
import com.lz.manage.model.dto.goal.GoalQuery;
import com.lz.manage.model.dto.goal.GoalInsert;
import com.lz.manage.model.dto.goal.GoalEdit;
import com.lz.manage.service.IGoalService;
import com.lz.common.utils.poi.ExcelUtil;
import com.lz.common.core.page.TableDataInfo;

/**
 * 目标Controller
 *
 * @author ruoyi
 * @date 2025-12-17
 */
@RestController
@RequestMapping("/manage/goal")
public class GoalController extends BaseController
{
    @Resource
    private IGoalService goalService;

    /**
     * 查询目标列表
     */
    @PreAuthorize("@ss.hasPermi('manage:goal:list')")
    @GetMapping("/list")
    public TableDataInfo list(GoalQuery goalQuery)
    {
        Goal goal = GoalQuery.queryToObj(goalQuery);
        startPage();
        List<Goal> list = goalService.selectGoalList(goal);
        List<GoalVo> listVo= list.stream().map(GoalVo::objToVo).collect(Collectors.toList());
        TableDataInfo table = getDataTable(list);
        table.setRows(listVo);
        return table;
    }

    /**
     * 导出目标列表
     */
    @PreAuthorize("@ss.hasPermi('manage:goal:export')")
    @Log(title = "目标", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, GoalQuery goalQuery)
    {
        Goal goal = GoalQuery.queryToObj(goalQuery);
        List<Goal> list = goalService.selectGoalList(goal);
        ExcelUtil<Goal> util = new ExcelUtil<Goal>(Goal.class);
        util.exportExcel(response, list, "目标数据");
    }

    /**
     * 获取目标详细信息
     */
    @PreAuthorize("@ss.hasPermi('manage:goal:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id)
    {
        Goal goal = goalService.selectGoalById(id);
        return success(GoalVo.objToVo(goal));
    }

    /**
     * 新增目标
     */
    @PreAuthorize("@ss.hasPermi('manage:goal:add')")
    @Log(title = "目标", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody GoalInsert goalInsert)
    {
        Goal goal = GoalInsert.insertToObj(goalInsert);
        return toAjax(goalService.insertGoal(goal));
    }

    /**
     * 修改目标
     */
    @PreAuthorize("@ss.hasPermi('manage:goal:edit')")
    @Log(title = "目标", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody GoalEdit goalEdit)
    {
        Goal goal = GoalEdit.editToObj(goalEdit);
        return toAjax(goalService.updateGoal(goal));
    }

    /**
     * 删除目标
     */
    @PreAuthorize("@ss.hasPermi('manage:goal:remove')")
    @Log(title = "目标", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        return toAjax(goalService.deleteGoalByIds(ids));
    }

    /**
     * 导入目标数据
     */
    @PreAuthorize("@ss.hasPermi('manage:goal:import')")
    @Log(title = "目标", businessType = BusinessType.IMPORT)
    @PostMapping("/importData")
    public AjaxResult importData(MultipartFile file, boolean updateSupport) throws Exception
    {
        ExcelUtil<Goal> util = new ExcelUtil<Goal>(Goal.class);
        List<Goal> goalList = util.importExcel(file.getInputStream());
        String operName = getUsername();
        String message = goalService.importGoalData(goalList, updateSupport, operName);
        return success(message);
    }

    /**
     * 下载目标导入模板
     */
    @PostMapping("/importTemplate")
    public void importTemplate(HttpServletResponse response)
    {
        ExcelUtil<Goal> util = new ExcelUtil<Goal>(Goal.class);
        util.importTemplateExcel(response, "目标数据");
    }
}
