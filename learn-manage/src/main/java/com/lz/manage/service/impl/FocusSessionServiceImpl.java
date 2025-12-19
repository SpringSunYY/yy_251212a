package com.lz.manage.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.lz.common.annotation.DataScope;
import com.lz.common.core.domain.entity.SysUser;
import com.lz.common.exception.ServiceException;
import com.lz.common.utils.DateUtils;
import com.lz.common.utils.SecurityUtils;
import com.lz.common.utils.StringUtils;
import com.lz.common.utils.bean.BeanValidators;
import com.lz.common.utils.spring.SpringUtils;
import com.lz.manage.mapper.FocusSessionMapper;
import com.lz.manage.model.domain.FocusSession;
import com.lz.manage.model.dto.focusSession.FocusSessionQuery;
import com.lz.manage.model.statistics.po.StatisticsPo;
import com.lz.manage.model.statistics.vo.StatisticsVo;
import com.lz.manage.model.vo.focusSession.FocusSessionVo;
import com.lz.manage.service.IFocusSessionService;
import com.lz.system.service.ISysUserService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import javax.validation.Validator;
import java.util.*;
import java.util.stream.Collectors;

/**
 * 专注记录Service业务层处理
 *
 * @author ruoyi
 * @date 2025-12-17
 */
@Service
public class FocusSessionServiceImpl extends ServiceImpl<FocusSessionMapper, FocusSession> implements IFocusSessionService {
    private static final Logger log = LoggerFactory.getLogger(FocusSessionServiceImpl.class);

    /**
     * 导入用户数据校验器
     */
    private static Validator validator;

    @Resource
    private FocusSessionMapper focusSessionMapper;

    @Resource
    private ISysUserService sysUserService;

    {
        validator = SpringUtils.getBean(Validator.class);
    }

    //region mybatis代码

    /**
     * 查询专注记录
     *
     * @param id 专注记录主键
     * @return 专注记录
     */
    @Override
    public FocusSession selectFocusSessionById(Long id) {
        return focusSessionMapper.selectFocusSessionById(id);
    }

    /**
     * 查询专注记录列表
     *
     * @param focusSession 专注记录
     * @return 专注记录
     */
    @DataScope(deptAlias = "tb_focus_session", userAlias = "tb_focus_session")
    @Override
    public List<FocusSession> selectFocusSessionList(FocusSession focusSession) {
        List<FocusSession> focusSessions = focusSessionMapper.selectFocusSessionList(focusSession);
        for (FocusSession info : focusSessions) {
            SysUser sysUser = sysUserService.selectUserById(info.getUserId());
            if (StringUtils.isNotNull(sysUser)) {
                info.setUserName(sysUser.getUserName());
            }
        }
        return focusSessions;
    }

    /**
     * 新增专注记录
     *
     * @param focusSession 专注记录
     * @return 结果
     */
    @Override
    public int insertFocusSession(FocusSession focusSession) {
        initDate(focusSession);
        focusSession.setUserId(SecurityUtils.getUserId());
        focusSession.setCreateTime(DateUtils.getNowDate());
        return focusSessionMapper.insertFocusSession(focusSession);
    }

    private static void initDate(FocusSession focusSession) {
        //结束时间-开始时间精确到秒
        if (StringUtils.isNull(focusSession.getStartTime()) || StringUtils.isNull(focusSession.getEndTime())) {
            throw new ServiceException("时间错误");
        }
        long l = focusSession.getEndTime().getTime() - focusSession.getStartTime().getTime();
        focusSession.setDuration(l / 1000);
    }

    /**
     * 修改专注记录
     *
     * @param focusSession 专注记录
     * @return 结果
     */
    @Override
    public int updateFocusSession(FocusSession focusSession) {
        initDate(focusSession);
        focusSession.setUpdateTime(DateUtils.getNowDate());
        return focusSessionMapper.updateFocusSession(focusSession);
    }

    /**
     * 批量删除专注记录
     *
     * @param ids 需要删除的专注记录主键
     * @return 结果
     */
    @Override
    public int deleteFocusSessionByIds(Long[] ids) {
        return focusSessionMapper.deleteFocusSessionByIds(ids);
    }

    /**
     * 删除专注记录信息
     *
     * @param id 专注记录主键
     * @return 结果
     */
    @Override
    public int deleteFocusSessionById(Long id) {
        return focusSessionMapper.deleteFocusSessionById(id);
    }

    //endregion
    @Override
    public QueryWrapper<FocusSession> getQueryWrapper(FocusSessionQuery focusSessionQuery) {
        QueryWrapper<FocusSession> queryWrapper = new QueryWrapper<>();
        //如果不使用params可以删除
        Map<String, Object> params = focusSessionQuery.getParams();
        if (StringUtils.isNull(params)) {
            params = new HashMap<>();
        }
        Long id = focusSessionQuery.getId();
        queryWrapper.eq(StringUtils.isNotNull(id), "id", id);

        String focusTitle = focusSessionQuery.getFocusTitle();
        queryWrapper.like(StringUtils.isNotEmpty(focusTitle), "focus_title", focusTitle);

        String focusMode = focusSessionQuery.getFocusMode();
        queryWrapper.like(StringUtils.isNotEmpty(focusMode), "focus_mode", focusMode);

        Date createTime = focusSessionQuery.getCreateTime();
        queryWrapper.between(StringUtils.isNotNull(params.get("beginCreateTime")) && StringUtils.isNotNull(params.get("endCreateTime")), "create_time", params.get("beginCreateTime"), params.get("endCreateTime"));

        Date updateTime = focusSessionQuery.getUpdateTime();
        queryWrapper.between(StringUtils.isNotNull(params.get("beginUpdateTime")) && StringUtils.isNotNull(params.get("endUpdateTime")), "update_time", params.get("beginUpdateTime"), params.get("endUpdateTime"));

        return queryWrapper;
    }

    @Override
    public List<FocusSessionVo> convertVoList(List<FocusSession> focusSessionList) {
        if (StringUtils.isEmpty(focusSessionList)) {
            return Collections.emptyList();
        }
        return focusSessionList.stream().map(FocusSessionVo::objToVo).collect(Collectors.toList());
    }

    /**
     * 导入专注记录数据
     *
     * @param focusSessionList 专注记录数据列表
     * @param isUpdateSupport  是否更新支持，如果已存在，则进行更新数据
     * @param operName         操作用户
     * @return 结果
     */
    @Override
    public String importFocusSessionData(List<FocusSession> focusSessionList, Boolean isUpdateSupport, String operName) {
        if (StringUtils.isNull(focusSessionList) || focusSessionList.size() == 0) {
            throw new ServiceException("导入专注记录数据不能为空！");
        }
        int successNum = 0;
        int failureNum = 0;
        StringBuilder successMsg = new StringBuilder();
        StringBuilder failureMsg = new StringBuilder();
        for (FocusSession focusSession : focusSessionList) {
            try {
                // 验证是否存在这个专注记录
                Long id = focusSession.getId();
                FocusSession focusSessionExist = null;
                if (StringUtils.isNotNull(id)) {
                    focusSessionExist = focusSessionMapper.selectFocusSessionById(id);
                }
                if (StringUtils.isNull(focusSessionExist)) {
                    BeanValidators.validateWithException(validator, focusSession);
                    focusSession.setCreateTime(DateUtils.getNowDate());
                    focusSessionMapper.insertFocusSession(focusSession);
                    successNum++;
                    String idStr = StringUtils.isNotNull(id) ? id.toString() : "新记录";
                    successMsg.append("<br/>" + successNum + "、专注记录 " + idStr + " 导入成功");
                } else if (isUpdateSupport) {
                    BeanValidators.validateWithException(validator, focusSession);
                    focusSession.setUpdateTime(DateUtils.getNowDate());
                    focusSessionMapper.updateFocusSession(focusSession);
                    successNum++;
                    successMsg.append("<br/>" + successNum + "、专注记录 " + id.toString() + " 更新成功");
                } else {
                    failureNum++;
                    String idStr = StringUtils.isNotNull(id) ? id.toString() : "未知";
                    failureMsg.append("<br/>" + failureNum + "、专注记录 " + idStr + " 已存在");
                }
            } catch (Exception e) {
                failureNum++;
                Long id = focusSession.getId();
                String idStr = StringUtils.isNotNull(id) ? id.toString() : "未知";
                String msg = "<br/>" + failureNum + "、专注记录 " + idStr + " 导入失败：";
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

    @Override
    public StatisticsVo statistics() {
        //根据每天统计出专注记录
        List<StatisticsPo> statistics = focusSessionMapper.statistics(SecurityUtils.getUserId());
        ArrayList<String> names = new ArrayList<>();
        ArrayList<Long> values = new ArrayList<>();
        for (StatisticsPo statisticsPo : statistics) {
            names.add(statisticsPo.getName());
            values.add(statisticsPo.getValue());
        }
        return new StatisticsVo(names, values);
    }

}
