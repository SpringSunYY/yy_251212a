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
import com.lz.manage.model.domain.TeamMembers;
import com.lz.manage.model.vo.teamMembers.TeamMembersVo;
import com.lz.manage.model.dto.teamMembers.TeamMembersQuery;
import com.lz.manage.model.dto.teamMembers.TeamMembersInsert;
import com.lz.manage.model.dto.teamMembers.TeamMembersEdit;
import com.lz.manage.service.ITeamMembersService;
import com.lz.common.utils.poi.ExcelUtil;
import com.lz.common.core.page.TableDataInfo;

/**
 * 队员Controller
 *
 * @author ruoyi
 * @date 2025-12-17
 */
@RestController
@RequestMapping("/manage/teamMembers")
public class TeamMembersController extends BaseController
{
    @Resource
    private ITeamMembersService teamMembersService;

    /**
     * 查询队员列表
     */
    @PreAuthorize("@ss.hasPermi('manage:teamMembers:list')")
    @GetMapping("/list")
    public TableDataInfo list(TeamMembersQuery teamMembersQuery)
    {
        TeamMembers teamMembers = TeamMembersQuery.queryToObj(teamMembersQuery);
        startPage();
        List<TeamMembers> list = teamMembersService.selectTeamMembersList(teamMembers);
        List<TeamMembersVo> listVo= list.stream().map(TeamMembersVo::objToVo).collect(Collectors.toList());
        TableDataInfo table = getDataTable(list);
        table.setRows(listVo);
        return table;
    }

    /**
     * 导出队员列表
     */
    @PreAuthorize("@ss.hasPermi('manage:teamMembers:export')")
    @Log(title = "队员", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, TeamMembersQuery teamMembersQuery)
    {
        TeamMembers teamMembers = TeamMembersQuery.queryToObj(teamMembersQuery);
        List<TeamMembers> list = teamMembersService.selectTeamMembersList(teamMembers);
        ExcelUtil<TeamMembers> util = new ExcelUtil<TeamMembers>(TeamMembers.class);
        util.exportExcel(response, list, "队员数据");
    }

    /**
     * 获取队员详细信息
     */
    @PreAuthorize("@ss.hasPermi('manage:teamMembers:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id)
    {
        TeamMembers teamMembers = teamMembersService.selectTeamMembersById(id);
        return success(TeamMembersVo.objToVo(teamMembers));
    }

    /**
     * 新增队员
     */
    @PreAuthorize("@ss.hasPermi('manage:teamMembers:add')")
    @Log(title = "队员", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody TeamMembersInsert teamMembersInsert)
    {
        TeamMembers teamMembers = TeamMembersInsert.insertToObj(teamMembersInsert);
        teamMembers.setUserId(getUserId());
        return toAjax(teamMembersService.insertTeamMembers(teamMembers));
    }

    /**
     * 修改队员
     */
    @PreAuthorize("@ss.hasPermi('manage:teamMembers:edit')")
    @Log(title = "队员", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody TeamMembersEdit teamMembersEdit)
    {
        TeamMembers teamMembers = TeamMembersEdit.editToObj(teamMembersEdit);
        return toAjax(teamMembersService.updateTeamMembers(teamMembers));
    }

    /**
     * 删除队员
     */
    @PreAuthorize("@ss.hasPermi('manage:teamMembers:remove')")
    @Log(title = "队员", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        return toAjax(teamMembersService.deleteTeamMembersByIds(ids));
    }

    /**
     * 导入队员数据
     */
    @PreAuthorize("@ss.hasPermi('manage:teamMembers:import')")
    @Log(title = "队员", businessType = BusinessType.IMPORT)
    @PostMapping("/importData")
    public AjaxResult importData(MultipartFile file, boolean updateSupport) throws Exception
    {
        ExcelUtil<TeamMembers> util = new ExcelUtil<TeamMembers>(TeamMembers.class);
        List<TeamMembers> teamMembersList = util.importExcel(file.getInputStream());
        String operName = getUsername();
        String message = teamMembersService.importTeamMembersData(teamMembersList, updateSupport, operName);
        return success(message);
    }

    /**
     * 下载队员导入模板
     */
    @PostMapping("/importTemplate")
    public void importTemplate(HttpServletResponse response)
    {
        ExcelUtil<TeamMembers> util = new ExcelUtil<TeamMembers>(TeamMembers.class);
        util.importTemplateExcel(response, "队员数据");
    }
}
