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
import com.lz.manage.model.domain.TodoTask;
import com.lz.manage.model.vo.todoTask.TodoTaskVo;
import com.lz.manage.model.dto.todoTask.TodoTaskQuery;
import com.lz.manage.model.dto.todoTask.TodoTaskInsert;
import com.lz.manage.model.dto.todoTask.TodoTaskEdit;
import com.lz.manage.service.ITodoTaskService;
import com.lz.common.utils.poi.ExcelUtil;
import com.lz.common.core.page.TableDataInfo;

/**
 * 待办事项Controller
 *
 * @author ruoyi
 * @date 2025-12-17
 */
@RestController
@RequestMapping("/manage/task")
public class TodoTaskController extends BaseController
{
    @Resource
    private ITodoTaskService todoTaskService;

    /**
     * 查询待办事项列表
     */
    @PreAuthorize("@ss.hasPermi('manage:task:list')")
    @GetMapping("/list")
    public TableDataInfo list(TodoTaskQuery todoTaskQuery)
    {
        TodoTask todoTask = TodoTaskQuery.queryToObj(todoTaskQuery);
        startPage();
        List<TodoTask> list = todoTaskService.selectTodoTaskList(todoTask);
        List<TodoTaskVo> listVo= list.stream().map(TodoTaskVo::objToVo).collect(Collectors.toList());
        TableDataInfo table = getDataTable(list);
        table.setRows(listVo);
        return table;
    }

    /**
     * 导出待办事项列表
     */
    @PreAuthorize("@ss.hasPermi('manage:task:export')")
    @Log(title = "待办事项", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, TodoTaskQuery todoTaskQuery)
    {
        TodoTask todoTask = TodoTaskQuery.queryToObj(todoTaskQuery);
        List<TodoTask> list = todoTaskService.selectTodoTaskList(todoTask);
        ExcelUtil<TodoTask> util = new ExcelUtil<TodoTask>(TodoTask.class);
        util.exportExcel(response, list, "待办事项数据");
    }

    /**
     * 获取待办事项详细信息
     */
    @PreAuthorize("@ss.hasPermi('manage:task:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id)
    {
        TodoTask todoTask = todoTaskService.selectTodoTaskById(id);
        return success(TodoTaskVo.objToVo(todoTask));
    }

    /**
     * 新增待办事项
     */
    @PreAuthorize("@ss.hasPermi('manage:task:add')")
    @Log(title = "待办事项", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody TodoTaskInsert todoTaskInsert)
    {
        TodoTask todoTask = TodoTaskInsert.insertToObj(todoTaskInsert);
        return toAjax(todoTaskService.insertTodoTask(todoTask));
    }

    /**
     * 修改待办事项
     */
    @PreAuthorize("@ss.hasPermi('manage:task:edit')")
    @Log(title = "待办事项", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody TodoTaskEdit todoTaskEdit)
    {
        TodoTask todoTask = TodoTaskEdit.editToObj(todoTaskEdit);
        return toAjax(todoTaskService.updateTodoTask(todoTask));
    }

    /**
     * 删除待办事项
     */
    @PreAuthorize("@ss.hasPermi('manage:task:remove')")
    @Log(title = "待办事项", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        return toAjax(todoTaskService.deleteTodoTaskByIds(ids));
    }

    /**
     * 导入待办事项数据
     */
    @PreAuthorize("@ss.hasPermi('manage:task:import')")
    @Log(title = "待办事项", businessType = BusinessType.IMPORT)
    @PostMapping("/importData")
    public AjaxResult importData(MultipartFile file, boolean updateSupport) throws Exception
    {
        ExcelUtil<TodoTask> util = new ExcelUtil<TodoTask>(TodoTask.class);
        List<TodoTask> todoTaskList = util.importExcel(file.getInputStream());
        String operName = getUsername();
        String message = todoTaskService.importTodoTaskData(todoTaskList, updateSupport, operName);
        return success(message);
    }

    /**
     * 下载待办事项导入模板
     */
    @PostMapping("/importTemplate")
    public void importTemplate(HttpServletResponse response)
    {
        ExcelUtil<TodoTask> util = new ExcelUtil<TodoTask>(TodoTask.class);
        util.importTemplateExcel(response, "待办事项数据");
    }
}
