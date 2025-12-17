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
import com.lz.manage.model.domain.TeamCheckin;
import com.lz.manage.model.vo.teamCheckin.TeamCheckinVo;
import com.lz.manage.model.dto.teamCheckin.TeamCheckinQuery;
import com.lz.manage.model.dto.teamCheckin.TeamCheckinInsert;
import com.lz.manage.model.dto.teamCheckin.TeamCheckinEdit;
import com.lz.manage.service.ITeamCheckinService;
import com.lz.common.utils.poi.ExcelUtil;
import com.lz.common.core.page.TableDataInfo;

/**
 * 组队打卡Controller
 *
 * @author ruoyi
 * @date 2025-12-17
 */
@RestController
@RequestMapping("/manage/teamCheckin")
public class TeamCheckinController extends BaseController
{
    @Resource
    private ITeamCheckinService teamCheckinService;

    /**
     * 查询组队打卡列表
     */
    @PreAuthorize("@ss.hasPermi('manage:teamCheckin:list')")
    @GetMapping("/list")
    public TableDataInfo list(TeamCheckinQuery teamCheckinQuery)
    {
        TeamCheckin teamCheckin = TeamCheckinQuery.queryToObj(teamCheckinQuery);
        startPage();
        List<TeamCheckin> list = teamCheckinService.selectTeamCheckinList(teamCheckin);
        List<TeamCheckinVo> listVo= list.stream().map(TeamCheckinVo::objToVo).collect(Collectors.toList());
        TableDataInfo table = getDataTable(list);
        table.setRows(listVo);
        return table;
    }

    /**
     * 导出组队打卡列表
     */
    @PreAuthorize("@ss.hasPermi('manage:teamCheckin:export')")
    @Log(title = "组队打卡", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, TeamCheckinQuery teamCheckinQuery)
    {
        TeamCheckin teamCheckin = TeamCheckinQuery.queryToObj(teamCheckinQuery);
        List<TeamCheckin> list = teamCheckinService.selectTeamCheckinList(teamCheckin);
        ExcelUtil<TeamCheckin> util = new ExcelUtil<TeamCheckin>(TeamCheckin.class);
        util.exportExcel(response, list, "组队打卡数据");
    }

    /**
     * 获取组队打卡详细信息
     */
    @PreAuthorize("@ss.hasPermi('manage:teamCheckin:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id)
    {
        TeamCheckin teamCheckin = teamCheckinService.selectTeamCheckinById(id);
        return success(TeamCheckinVo.objToVo(teamCheckin));
    }

    /**
     * 新增组队打卡
     */
    @PreAuthorize("@ss.hasPermi('manage:teamCheckin:add')")
    @Log(title = "组队打卡", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody TeamCheckinInsert teamCheckinInsert)
    {
        TeamCheckin teamCheckin = TeamCheckinInsert.insertToObj(teamCheckinInsert);
        return toAjax(teamCheckinService.insertTeamCheckin(teamCheckin));
    }

    /**
     * 修改组队打卡
     */
    @PreAuthorize("@ss.hasPermi('manage:teamCheckin:edit')")
    @Log(title = "组队打卡", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody TeamCheckinEdit teamCheckinEdit)
    {
        TeamCheckin teamCheckin = TeamCheckinEdit.editToObj(teamCheckinEdit);
        return toAjax(teamCheckinService.updateTeamCheckin(teamCheckin));
    }

    /**
     * 删除组队打卡
     */
    @PreAuthorize("@ss.hasPermi('manage:teamCheckin:remove')")
    @Log(title = "组队打卡", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        return toAjax(teamCheckinService.deleteTeamCheckinByIds(ids));
    }

    /**
     * 导入组队打卡数据
     */
    @PreAuthorize("@ss.hasPermi('manage:teamCheckin:import')")
    @Log(title = "组队打卡", businessType = BusinessType.IMPORT)
    @PostMapping("/importData")
    public AjaxResult importData(MultipartFile file, boolean updateSupport) throws Exception
    {
        ExcelUtil<TeamCheckin> util = new ExcelUtil<TeamCheckin>(TeamCheckin.class);
        List<TeamCheckin> teamCheckinList = util.importExcel(file.getInputStream());
        String operName = getUsername();
        String message = teamCheckinService.importTeamCheckinData(teamCheckinList, updateSupport, operName);
        return success(message);
    }

    /**
     * 下载组队打卡导入模板
     */
    @PostMapping("/importTemplate")
    public void importTemplate(HttpServletResponse response)
    {
        ExcelUtil<TeamCheckin> util = new ExcelUtil<TeamCheckin>(TeamCheckin.class);
        util.importTemplateExcel(response, "组队打卡数据");
    }
}
