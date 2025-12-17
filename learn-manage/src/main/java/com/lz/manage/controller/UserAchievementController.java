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
import com.lz.manage.model.domain.UserAchievement;
import com.lz.manage.model.vo.userAchievement.UserAchievementVo;
import com.lz.manage.model.dto.userAchievement.UserAchievementQuery;
import com.lz.manage.model.dto.userAchievement.UserAchievementInsert;
import com.lz.manage.model.dto.userAchievement.UserAchievementEdit;
import com.lz.manage.service.IUserAchievementService;
import com.lz.common.utils.poi.ExcelUtil;
import com.lz.common.core.page.TableDataInfo;

/**
 * 用户成就Controller
 *
 * @author ruoyi
 * @date 2025-12-17
 */
@RestController
@RequestMapping("/manage/userAchievement")
public class UserAchievementController extends BaseController
{
    @Resource
    private IUserAchievementService userAchievementService;

    /**
     * 查询用户成就列表
     */
    @PreAuthorize("@ss.hasPermi('manage:userAchievement:list')")
    @GetMapping("/list")
    public TableDataInfo list(UserAchievementQuery userAchievementQuery)
    {
        UserAchievement userAchievement = UserAchievementQuery.queryToObj(userAchievementQuery);
        startPage();
        List<UserAchievement> list = userAchievementService.selectUserAchievementList(userAchievement);
        List<UserAchievementVo> listVo= list.stream().map(UserAchievementVo::objToVo).collect(Collectors.toList());
        TableDataInfo table = getDataTable(list);
        table.setRows(listVo);
        return table;
    }

    /**
     * 导出用户成就列表
     */
    @PreAuthorize("@ss.hasPermi('manage:userAchievement:export')")
    @Log(title = "用户成就", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, UserAchievementQuery userAchievementQuery)
    {
        UserAchievement userAchievement = UserAchievementQuery.queryToObj(userAchievementQuery);
        List<UserAchievement> list = userAchievementService.selectUserAchievementList(userAchievement);
        ExcelUtil<UserAchievement> util = new ExcelUtil<UserAchievement>(UserAchievement.class);
        util.exportExcel(response, list, "用户成就数据");
    }

    /**
     * 获取用户成就详细信息
     */
    @PreAuthorize("@ss.hasPermi('manage:userAchievement:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id)
    {
        UserAchievement userAchievement = userAchievementService.selectUserAchievementById(id);
        return success(UserAchievementVo.objToVo(userAchievement));
    }

    /**
     * 新增用户成就
     */
    @PreAuthorize("@ss.hasPermi('manage:userAchievement:add')")
    @Log(title = "用户成就", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody UserAchievementInsert userAchievementInsert)
    {
        UserAchievement userAchievement = UserAchievementInsert.insertToObj(userAchievementInsert);
        return toAjax(userAchievementService.insertUserAchievement(userAchievement));
    }

    /**
     * 修改用户成就
     */
    @PreAuthorize("@ss.hasPermi('manage:userAchievement:edit')")
    @Log(title = "用户成就", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody UserAchievementEdit userAchievementEdit)
    {
        UserAchievement userAchievement = UserAchievementEdit.editToObj(userAchievementEdit);
        return toAjax(userAchievementService.updateUserAchievement(userAchievement));
    }

    /**
     * 删除用户成就
     */
    @PreAuthorize("@ss.hasPermi('manage:userAchievement:remove')")
    @Log(title = "用户成就", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        return toAjax(userAchievementService.deleteUserAchievementByIds(ids));
    }

    /**
     * 导入用户成就数据
     */
    @PreAuthorize("@ss.hasPermi('manage:userAchievement:import')")
    @Log(title = "用户成就", businessType = BusinessType.IMPORT)
    @PostMapping("/importData")
    public AjaxResult importData(MultipartFile file, boolean updateSupport) throws Exception
    {
        ExcelUtil<UserAchievement> util = new ExcelUtil<UserAchievement>(UserAchievement.class);
        List<UserAchievement> userAchievementList = util.importExcel(file.getInputStream());
        String operName = getUsername();
        String message = userAchievementService.importUserAchievementData(userAchievementList, updateSupport, operName);
        return success(message);
    }

    /**
     * 下载用户成就导入模板
     */
    @PostMapping("/importTemplate")
    public void importTemplate(HttpServletResponse response)
    {
        ExcelUtil<UserAchievement> util = new ExcelUtil<UserAchievement>(UserAchievement.class);
        util.importTemplateExcel(response, "用户成就数据");
    }
}
