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
import com.lz.manage.model.domain.Achievement;
import com.lz.manage.model.vo.achievement.AchievementVo;
import com.lz.manage.model.dto.achievement.AchievementQuery;
import com.lz.manage.model.dto.achievement.AchievementInsert;
import com.lz.manage.model.dto.achievement.AchievementEdit;
import com.lz.manage.service.IAchievementService;
import com.lz.common.utils.poi.ExcelUtil;
import com.lz.common.core.page.TableDataInfo;

/**
 * 成就定义Controller
 *
 * @author YY
 * @date 2025-12-17
 */
@RestController
@RequestMapping("/manage/achievement")
public class AchievementController extends BaseController
{
    @Resource
    private IAchievementService achievementService;

    /**
     * 查询成就定义列表
     */
    @PreAuthorize("@ss.hasPermi('manage:achievement:list')")
    @GetMapping("/list")
    public TableDataInfo list(AchievementQuery achievementQuery)
    {
        Achievement achievement = AchievementQuery.queryToObj(achievementQuery);
        startPage();
        List<Achievement> list = achievementService.selectAchievementList(achievement);
        List<AchievementVo> listVo= list.stream().map(AchievementVo::objToVo).collect(Collectors.toList());
        TableDataInfo table = getDataTable(list);
        table.setRows(listVo);
        return table;
    }

    /**
     * 导出成就定义列表
     */
    @PreAuthorize("@ss.hasPermi('manage:achievement:export')")
    @Log(title = "成就定义", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, AchievementQuery achievementQuery)
    {
        Achievement achievement = AchievementQuery.queryToObj(achievementQuery);
        List<Achievement> list = achievementService.selectAchievementList(achievement);
        ExcelUtil<Achievement> util = new ExcelUtil<Achievement>(Achievement.class);
        util.exportExcel(response, list, "成就定义数据");
    }

    /**
     * 获取成就定义详细信息
     */
    @PreAuthorize("@ss.hasPermi('manage:achievement:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id)
    {
        Achievement achievement = achievementService.selectAchievementById(id);
        return success(AchievementVo.objToVo(achievement));
    }

    /**
     * 新增成就定义
     */
    @PreAuthorize("@ss.hasPermi('manage:achievement:add')")
    @Log(title = "成就定义", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody AchievementInsert achievementInsert)
    {
        Achievement achievement = AchievementInsert.insertToObj(achievementInsert);
        return toAjax(achievementService.insertAchievement(achievement));
    }

    /**
     * 修改成就定义
     */
    @PreAuthorize("@ss.hasPermi('manage:achievement:edit')")
    @Log(title = "成就定义", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody AchievementEdit achievementEdit)
    {
        Achievement achievement = AchievementEdit.editToObj(achievementEdit);
        return toAjax(achievementService.updateAchievement(achievement));
    }

    /**
     * 删除成就定义
     */
    @PreAuthorize("@ss.hasPermi('manage:achievement:remove')")
    @Log(title = "成就定义", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        return toAjax(achievementService.deleteAchievementByIds(ids));
    }

    /**
     * 导入成就定义数据
     */
    @PreAuthorize("@ss.hasPermi('manage:achievement:import')")
    @Log(title = "成就定义", businessType = BusinessType.IMPORT)
    @PostMapping("/importData")
    public AjaxResult importData(MultipartFile file, boolean updateSupport) throws Exception
    {
        ExcelUtil<Achievement> util = new ExcelUtil<Achievement>(Achievement.class);
        List<Achievement> achievementList = util.importExcel(file.getInputStream());
        String operName = getUsername();
        String message = achievementService.importAchievementData(achievementList, updateSupport, operName);
        return success(message);
    }

    /**
     * 下载成就定义导入模板
     */
    @PostMapping("/importTemplate")
    public void importTemplate(HttpServletResponse response)
    {
        ExcelUtil<Achievement> util = new ExcelUtil<Achievement>(Achievement.class);
        util.importTemplateExcel(response, "成就定义数据");
    }
}
