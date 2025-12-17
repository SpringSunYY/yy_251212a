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
import com.lz.manage.model.domain.Team;
import com.lz.manage.model.vo.team.TeamVo;
import com.lz.manage.model.dto.team.TeamQuery;
import com.lz.manage.model.dto.team.TeamInsert;
import com.lz.manage.model.dto.team.TeamEdit;
import com.lz.manage.service.ITeamService;
import com.lz.common.utils.poi.ExcelUtil;
import com.lz.common.core.page.TableDataInfo;

/**
 * 组队Controller
 *
 * @author ruoyi
 * @date 2025-12-17
 */
@RestController
@RequestMapping("/manage/team")
public class TeamController extends BaseController
{
    @Resource
    private ITeamService teamService;

    /**
     * 查询组队列表
     */
    @PreAuthorize("@ss.hasPermi('manage:team:list')")
    @GetMapping("/list")
    public TableDataInfo list(TeamQuery teamQuery)
    {
        Team team = TeamQuery.queryToObj(teamQuery);
        startPage();
        List<Team> list = teamService.selectTeamList(team);
        List<TeamVo> listVo= list.stream().map(TeamVo::objToVo).collect(Collectors.toList());
        TableDataInfo table = getDataTable(list);
        table.setRows(listVo);
        return table;
    }

    /**
     * 导出组队列表
     */
    @PreAuthorize("@ss.hasPermi('manage:team:export')")
    @Log(title = "组队", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, TeamQuery teamQuery)
    {
        Team team = TeamQuery.queryToObj(teamQuery);
        List<Team> list = teamService.selectTeamList(team);
        ExcelUtil<Team> util = new ExcelUtil<Team>(Team.class);
        util.exportExcel(response, list, "组队数据");
    }

    /**
     * 获取组队详细信息
     */
    @PreAuthorize("@ss.hasPermi('manage:team:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id)
    {
        Team team = teamService.selectTeamById(id);
        return success(TeamVo.objToVo(team));
    }

    /**
     * 新增组队
     */
    @PreAuthorize("@ss.hasPermi('manage:team:add')")
    @Log(title = "组队", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody TeamInsert teamInsert)
    {
        Team team = TeamInsert.insertToObj(teamInsert);
        return toAjax(teamService.insertTeam(team));
    }

    /**
     * 修改组队
     */
    @PreAuthorize("@ss.hasPermi('manage:team:edit')")
    @Log(title = "组队", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody TeamEdit teamEdit)
    {
        Team team = TeamEdit.editToObj(teamEdit);
        return toAjax(teamService.updateTeam(team));
    }

    /**
     * 删除组队
     */
    @PreAuthorize("@ss.hasPermi('manage:team:remove')")
    @Log(title = "组队", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        return toAjax(teamService.deleteTeamByIds(ids));
    }

    /**
     * 导入组队数据
     */
    @PreAuthorize("@ss.hasPermi('manage:team:import')")
    @Log(title = "组队", businessType = BusinessType.IMPORT)
    @PostMapping("/importData")
    public AjaxResult importData(MultipartFile file, boolean updateSupport) throws Exception
    {
        ExcelUtil<Team> util = new ExcelUtil<Team>(Team.class);
        List<Team> teamList = util.importExcel(file.getInputStream());
        String operName = getUsername();
        String message = teamService.importTeamData(teamList, updateSupport, operName);
        return success(message);
    }

    /**
     * 下载组队导入模板
     */
    @PostMapping("/importTemplate")
    public void importTemplate(HttpServletResponse response)
    {
        ExcelUtil<Team> util = new ExcelUtil<Team>(Team.class);
        util.importTemplateExcel(response, "组队数据");
    }
}
