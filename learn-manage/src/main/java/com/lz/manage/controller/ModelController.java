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
import com.lz.manage.model.domain.Model;
import com.lz.manage.model.vo.model.ModelVo;
import com.lz.manage.model.dto.model.ModelQuery;
import com.lz.manage.model.dto.model.ModelInsert;
import com.lz.manage.model.dto.model.ModelEdit;
import com.lz.manage.service.IModelService;
import com.lz.common.utils.poi.ExcelUtil;
import com.lz.common.core.page.TableDataInfo;

/**
 * 模式信息Controller
 *
 * @author ruoyi
 * @date 2025-12-21
 */
@RestController
@RequestMapping("/manage/model")
public class ModelController extends BaseController
{
    @Resource
    private IModelService modelService;

    /**
     * 查询模式信息列表
     */
    @PreAuthorize("@ss.hasPermi('manage:model:list')")
    @GetMapping("/list")
    public TableDataInfo list(ModelQuery modelQuery)
    {
        Model model = ModelQuery.queryToObj(modelQuery);
        startPage();
        List<Model> list = modelService.selectModelList(model);
        List<ModelVo> listVo= list.stream().map(ModelVo::objToVo).collect(Collectors.toList());
        TableDataInfo table = getDataTable(list);
        table.setRows(listVo);
        return table;
    }

    /**
     * 导出模式信息列表
     */
    @PreAuthorize("@ss.hasPermi('manage:model:export')")
    @Log(title = "模式信息", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, ModelQuery modelQuery)
    {
        Model model = ModelQuery.queryToObj(modelQuery);
        List<Model> list = modelService.selectModelList(model);
        ExcelUtil<Model> util = new ExcelUtil<Model>(Model.class);
        util.exportExcel(response, list, "模式信息数据");
    }

    /**
     * 获取模式信息详细信息
     */
    @PreAuthorize("@ss.hasPermi('manage:model:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id)
    {
        Model model = modelService.selectModelById(id);
        return success(ModelVo.objToVo(model));
    }

    /**
     * 新增模式信息
     */
    @PreAuthorize("@ss.hasPermi('manage:model:add')")
    @Log(title = "模式信息", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody ModelInsert modelInsert)
    {
        Model model = ModelInsert.insertToObj(modelInsert);
        return toAjax(modelService.insertModel(model));
    }

    /**
     * 修改模式信息
     */
    @PreAuthorize("@ss.hasPermi('manage:model:edit')")
    @Log(title = "模式信息", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody ModelEdit modelEdit)
    {
        Model model = ModelEdit.editToObj(modelEdit);
        return toAjax(modelService.updateModel(model));
    }

    /**
     * 删除模式信息
     */
    @PreAuthorize("@ss.hasPermi('manage:model:remove')")
    @Log(title = "模式信息", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        return toAjax(modelService.deleteModelByIds(ids));
    }

    /**
     * 导入模式信息数据
     */
    @PreAuthorize("@ss.hasPermi('manage:model:import')")
    @Log(title = "模式信息", businessType = BusinessType.IMPORT)
    @PostMapping("/importData")
    public AjaxResult importData(MultipartFile file, boolean updateSupport) throws Exception
    {
        ExcelUtil<Model> util = new ExcelUtil<Model>(Model.class);
        List<Model> modelList = util.importExcel(file.getInputStream());
        String operName = getUsername();
        String message = modelService.importModelData(modelList, updateSupport, operName);
        return success(message);
    }

    /**
     * 下载模式信息导入模板
     */
    @PostMapping("/importTemplate")
    public void importTemplate(HttpServletResponse response)
    {
        ExcelUtil<Model> util = new ExcelUtil<Model>(Model.class);
        util.importTemplateExcel(response, "模式信息数据");
    }
}
