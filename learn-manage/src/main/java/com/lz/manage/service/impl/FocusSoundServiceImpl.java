package com.lz.manage.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.lz.common.annotation.DataScope;
import com.lz.common.core.domain.entity.SysUser;
import com.lz.common.exception.ServiceException;
import com.lz.common.utils.SecurityUtils;
import com.lz.common.utils.StringUtils;
import com.lz.common.utils.bean.BeanValidators;
import com.lz.common.utils.spring.SpringUtils;
import com.lz.manage.mapper.FocusSoundMapper;
import com.lz.manage.model.domain.FocusSound;
import com.lz.manage.model.dto.focusSound.FocusSoundQuery;
import com.lz.manage.model.vo.focusSound.FocusSoundVo;
import com.lz.manage.service.IFocusSoundService;
import com.lz.system.service.ISysUserService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import javax.validation.Validator;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * 专注音效Service业务层处理
 *
 * @author ruoyi
 * @date 2025-12-17
 */
@Service
public class FocusSoundServiceImpl extends ServiceImpl<FocusSoundMapper, FocusSound> implements IFocusSoundService {
    private static final Logger log = LoggerFactory.getLogger(FocusSoundServiceImpl.class);

    /**
     * 导入用户数据校验器
     */
    private static Validator validator;

    @Resource
    private FocusSoundMapper focusSoundMapper;
    @Resource
    private ISysUserService sysUserService;

    {
        validator = SpringUtils.getBean(Validator.class);
    }

    //region mybatis代码

    /**
     * 查询专注音效
     *
     * @param id 专注音效主键
     * @return 专注音效
     */
    @Override
    public FocusSound selectFocusSoundById(Long id) {
        return focusSoundMapper.selectFocusSoundById(id);
    }

    /**
     * 查询专注音效列表
     *
     * @param focusSound 专注音效
     * @return 专注音效
     */
    @DataScope(deptAlias = "tb_focus_sound", userAlias = "tb_focus_sound")
    @Override
    public List<FocusSound> selectFocusSoundList(FocusSound focusSound) {
        List<FocusSound> focusSounds = focusSoundMapper.selectFocusSoundList(focusSound);
        for (FocusSound info : focusSounds) {
            SysUser sysUser = sysUserService.selectUserById(info.getUserId());
            if (StringUtils.isNotNull(sysUser)) {
                info.setUserName(sysUser.getUserName());
            }
        }
        return focusSounds;
    }

    /**
     * 新增专注音效
     *
     * @param focusSound 专注音效
     * @return 结果
     */
    @Override
    public int insertFocusSound(FocusSound focusSound) {
        focusSound.setUserId(SecurityUtils.getUserId());
        return focusSoundMapper.insertFocusSound(focusSound);
    }

    /**
     * 修改专注音效
     *
     * @param focusSound 专注音效
     * @return 结果
     */
    @Override
    public int updateFocusSound(FocusSound focusSound) {
        return focusSoundMapper.updateFocusSound(focusSound);
    }

    /**
     * 批量删除专注音效
     *
     * @param ids 需要删除的专注音效主键
     * @return 结果
     */
    @Override
    public int deleteFocusSoundByIds(Long[] ids) {
        return focusSoundMapper.deleteFocusSoundByIds(ids);
    }

    /**
     * 删除专注音效信息
     *
     * @param id 专注音效主键
     * @return 结果
     */
    @Override
    public int deleteFocusSoundById(Long id) {
        return focusSoundMapper.deleteFocusSoundById(id);
    }

    //endregion
    @Override
    public QueryWrapper<FocusSound> getQueryWrapper(FocusSoundQuery focusSoundQuery) {
        QueryWrapper<FocusSound> queryWrapper = new QueryWrapper<>();
        //如果不使用params可以删除
        Map<String, Object> params = focusSoundQuery.getParams();
        if (StringUtils.isNull(params)) {
            params = new HashMap<>();
        }
        Long id = focusSoundQuery.getId();
        queryWrapper.eq(StringUtils.isNotNull(id), "id", id);

        String name = focusSoundQuery.getName();
        queryWrapper.like(StringUtils.isNotEmpty(name), "name", name);

        return queryWrapper;
    }

    @Override
    public List<FocusSoundVo> convertVoList(List<FocusSound> focusSoundList) {
        if (StringUtils.isEmpty(focusSoundList)) {
            return Collections.emptyList();
        }
        return focusSoundList.stream().map(FocusSoundVo::objToVo).collect(Collectors.toList());
    }

    /**
     * 导入专注音效数据
     *
     * @param focusSoundList  专注音效数据列表
     * @param isUpdateSupport 是否更新支持，如果已存在，则进行更新数据
     * @param operName        操作用户
     * @return 结果
     */
    @Override
    public String importFocusSoundData(List<FocusSound> focusSoundList, Boolean isUpdateSupport, String operName) {
        if (StringUtils.isNull(focusSoundList) || focusSoundList.size() == 0) {
            throw new ServiceException("导入专注音效数据不能为空！");
        }
        int successNum = 0;
        int failureNum = 0;
        StringBuilder successMsg = new StringBuilder();
        StringBuilder failureMsg = new StringBuilder();
        for (FocusSound focusSound : focusSoundList) {
            try {
                // 验证是否存在这个专注音效
                Long id = focusSound.getId();
                FocusSound focusSoundExist = null;
                if (StringUtils.isNotNull(id)) {
                    focusSoundExist = focusSoundMapper.selectFocusSoundById(id);
                }
                if (StringUtils.isNull(focusSoundExist)) {
                    BeanValidators.validateWithException(validator, focusSound);
                    focusSoundMapper.insertFocusSound(focusSound);
                    successNum++;
                    String idStr = StringUtils.isNotNull(id) ? id.toString() : "新记录";
                    successMsg.append("<br/>" + successNum + "、专注音效 " + idStr + " 导入成功");
                } else if (isUpdateSupport) {
                    BeanValidators.validateWithException(validator, focusSound);
                    focusSoundMapper.updateFocusSound(focusSound);
                    successNum++;
                    successMsg.append("<br/>" + successNum + "、专注音效 " + id.toString() + " 更新成功");
                } else {
                    failureNum++;
                    String idStr = StringUtils.isNotNull(id) ? id.toString() : "未知";
                    failureMsg.append("<br/>" + failureNum + "、专注音效 " + idStr + " 已存在");
                }
            } catch (Exception e) {
                failureNum++;
                Long id = focusSound.getId();
                String idStr = StringUtils.isNotNull(id) ? id.toString() : "未知";
                String msg = "<br/>" + failureNum + "、专注音效 " + idStr + " 导入失败：";
                failureMsg.append(msg + e.getMessage());
                log.error(msg, e);
            }
        }
        if (failureNum > 0) {
            failureMsg.insert(0, "很抱歉，导入失败！共 " + failureNum + " 条数据格式不正确，错误如下：");
            throw new ServiceException(failureMsg.toString());
        } else {
            successMsg.insert(0, "恭喜您，数据已全部导入成功！共 " + successNum + " 条，数据如下：");
        }
        return successMsg.toString();
    }

}
