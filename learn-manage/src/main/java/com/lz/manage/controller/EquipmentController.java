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
import com.lz.manage.model.domain.Equipment;
import com.lz.manage.model.vo.equipment.EquipmentVo;
import com.lz.manage.model.dto.equipment.EquipmentQuery;
import com.lz.manage.model.dto.equipment.EquipmentInsert;
import com.lz.manage.model.dto.equipment.EquipmentEdit;
import com.lz.manage.service.IEquipmentService;
import com.lz.common.utils.poi.ExcelUtil;
import com.lz.common.core.page.TableDataInfo;

/**
 * 设备信息Controller
 *
 * @author ruoyi
 * @date 2025-12-20
 */
@RestController
@RequestMapping("/manage/equipment")
public class EquipmentController extends BaseController
{
    @Resource
    private IEquipmentService equipmentService;

    /**
     * 查询设备信息列表
     */
    @PreAuthorize("@ss.hasPermi('manage:equipment:list')")
    @GetMapping("/list")
    public TableDataInfo list(EquipmentQuery equipmentQuery)
    {
        Equipment equipment = EquipmentQuery.queryToObj(equipmentQuery);
        startPage();
        List<Equipment> list = equipmentService.selectEquipmentList(equipment);
        List<EquipmentVo> listVo= list.stream().map(EquipmentVo::objToVo).collect(Collectors.toList());
        TableDataInfo table = getDataTable(list);
        table.setRows(listVo);
        return table;
    }

    /**
     * 导出设备信息列表
     */
    @PreAuthorize("@ss.hasPermi('manage:equipment:export')")
    @Log(title = "设备信息", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, EquipmentQuery equipmentQuery)
    {
        Equipment equipment = EquipmentQuery.queryToObj(equipmentQuery);
        List<Equipment> list = equipmentService.selectEquipmentList(equipment);
        ExcelUtil<Equipment> util = new ExcelUtil<Equipment>(Equipment.class);
        util.exportExcel(response, list, "设备信息数据");
    }

    /**
     * 获取设备信息详细信息
     */
    @PreAuthorize("@ss.hasPermi('manage:equipment:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id)
    {
        Equipment equipment = equipmentService.selectEquipmentById(id);
        return success(EquipmentVo.objToVo(equipment));
    }

    /**
     * 新增设备信息
     */
    @PreAuthorize("@ss.hasPermi('manage:equipment:add')")
    @Log(title = "设备信息", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody EquipmentInsert equipmentInsert)
    {
        Equipment equipment = EquipmentInsert.insertToObj(equipmentInsert);
        return toAjax(equipmentService.insertEquipment(equipment));
    }

    /**
     * 修改设备信息
     */
    @PreAuthorize("@ss.hasPermi('manage:equipment:edit')")
    @Log(title = "设备信息", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody EquipmentEdit equipmentEdit)
    {
        Equipment equipment = EquipmentEdit.editToObj(equipmentEdit);
        return toAjax(equipmentService.updateEquipment(equipment));
    }

    /**
     * 删除设备信息
     */
    @PreAuthorize("@ss.hasPermi('manage:equipment:remove')")
    @Log(title = "设备信息", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        return toAjax(equipmentService.deleteEquipmentByIds(ids));
    }

    /**
     * 导入设备信息数据
     */
    @PreAuthorize("@ss.hasPermi('manage:equipment:import')")
    @Log(title = "设备信息", businessType = BusinessType.IMPORT)
    @PostMapping("/importData")
    public AjaxResult importData(MultipartFile file, boolean updateSupport) throws Exception
    {
        ExcelUtil<Equipment> util = new ExcelUtil<Equipment>(Equipment.class);
        List<Equipment> equipmentList = util.importExcel(file.getInputStream());
        String operName = getUsername();
        String message = equipmentService.importEquipmentData(equipmentList, updateSupport, operName);
        return success(message);
    }

    /**
     * 下载设备信息导入模板
     */
    @PostMapping("/importTemplate")
    public void importTemplate(HttpServletResponse response)
    {
        ExcelUtil<Equipment> util = new ExcelUtil<Equipment>(Equipment.class);
        util.importTemplateExcel(response, "设备信息数据");
    }
}
