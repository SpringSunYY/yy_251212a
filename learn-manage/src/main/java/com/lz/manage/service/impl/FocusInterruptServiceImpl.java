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
import com.lz.manage.mapper.FocusInterruptMapper;
import com.lz.manage.model.domain.FocusInterrupt;
import com.lz.manage.model.dto.focusInterrupt.FocusInterruptQuery;
import com.lz.manage.model.statistics.po.StatisticsPo;
import com.lz.manage.model.statistics.vo.StatisticsVo;
import com.lz.manage.model.vo.focusInterrupt.FocusInterruptVo;
import com.lz.manage.service.IFocusInterruptService;
import com.lz.system.service.ISysUserService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import javax.validation.Validator;
import java.util.*;
import java.util.stream.Collectors;

/**
 * 干扰屏蔽Service业务层处理
 *
 * @author ruoyi
 * @date 2025-12-17
 */
@Service
public class FocusInterruptServiceImpl extends ServiceImpl<FocusInterruptMapper, FocusInterrupt> implements IFocusInterruptService {
    private static final Logger log = LoggerFactory.getLogger(FocusInterruptServiceImpl.class);

    /**
     * 导入用户数据校验器
     */
    private static Validator validator;

    @Resource
    private FocusInterruptMapper focusInterruptMapper;

    @Resource
    private ISysUserService sysUserService;

    {
        validator = SpringUtils.getBean(Validator.class);
    }

    //region mybatis代码

    /**
     * 查询干扰屏蔽
     *
     * @param id 干扰屏蔽主键
     * @return 干扰屏蔽
     */
    @Override
    public FocusInterrupt selectFocusInterruptById(Long id) {
        return focusInterruptMapper.selectFocusInterruptById(id);
    }

    /**
     * 查询干扰屏蔽列表
     *
     * @param focusInterrupt 干扰屏蔽
     * @return 干扰屏蔽
     */
    @DataScope(deptAlias = "tb_focus_interrupt", userAlias = "tb_focus_interrupt")
    @Override
    public List<FocusInterrupt> selectFocusInterruptList(FocusInterrupt focusInterrupt) {
        List<FocusInterrupt> focusInterrupts = focusInterruptMapper.selectFocusInterruptList(focusInterrupt);
        for (FocusInterrupt info : focusInterrupts) {
            SysUser sysUser = sysUserService.selectUserById(info.getUserId());
            if (StringUtils.isNotNull(sysUser)) {
                info.setUserName(sysUser.getUserName());
            }
        }
        return focusInterrupts;
    }

    /**
     * 新增干扰屏蔽
     *
     * @param focusInterrupt 干扰屏蔽
     * @return 结果
     */
    @Override
    public int insertFocusInterrupt(FocusInterrupt focusInterrupt) {
        initDate(focusInterrupt);
        // 以当前登录用户为准，前端传入的 userId 不可信
        focusInterrupt.setUserId(SecurityUtils.getUserId());
        focusInterrupt.setCreateTime(DateUtils.getNowDate());
        return focusInterruptMapper.insertFocusInterrupt(focusInterrupt);
    }

    /**
     * 根据开始和结束时间初始化时长（秒）
     */
    private static void initDate(FocusInterrupt focusInterrupt) {
        if (StringUtils.isNull(focusInterrupt.getStartTime()) || StringUtils.isNull(focusInterrupt.getEndTime())) {
            throw new ServiceException("时间错误");
        }
        long diff = focusInterrupt.getEndTime().getTime() - focusInterrupt.getStartTime().getTime();
        // 统一按秒记录时长，保持与专注模式一致
        focusInterrupt.setDuration(diff / 1000);
    }

    /**
     * 修改干扰屏蔽
     *
     * @param focusInterrupt 干扰屏蔽
     * @return 结果
     */
    @Override
    public int updateFocusInterrupt(FocusInterrupt focusInterrupt) {
        initDate(focusInterrupt);
        focusInterrupt.setUpdateTime(DateUtils.getNowDate());
        return focusInterruptMapper.updateFocusInterrupt(focusInterrupt);
    }

    /**
     * 批量删除干扰屏蔽
     *
     * @param ids 需要删除的干扰屏蔽主键
     * @return 结果
     */
    @Override
    public int deleteFocusInterruptByIds(Long[] ids) {
        return focusInterruptMapper.deleteFocusInterruptByIds(ids);
    }

    /**
     * 删除干扰屏蔽信息
     *
     * @param id 干扰屏蔽主键
     * @return 结果
     */
    @Override
    public int deleteFocusInterruptById(Long id) {
        return focusInterruptMapper.deleteFocusInterruptById(id);
    }

    //endregion
    @Override
    public QueryWrapper<FocusInterrupt> getQueryWrapper(FocusInterruptQuery focusInterruptQuery) {
        QueryWrapper<FocusInterrupt> queryWrapper = new QueryWrapper<>();
        //如果不使用params可以删除
        Map<String, Object> params = focusInterruptQuery.getParams();
        if (StringUtils.isNull(params)) {
            params = new HashMap<>();
        }
        Long id = focusInterruptQuery.getId();
        queryWrapper.eq(StringUtils.isNotNull(id), "id", id);

        String focusTitle = focusInterruptQuery.getFocusTitle();
        queryWrapper.like(StringUtils.isNotEmpty(focusTitle), "focus_title", focusTitle);

        Date createTime = focusInterruptQuery.getCreateTime();
        queryWrapper.between(StringUtils.isNotNull(params.get("beginCreateTime")) && StringUtils.isNotNull(params.get("endCreateTime")), "create_time", params.get("beginCreateTime"), params.get("endCreateTime"));

        Date updateTime = focusInterruptQuery.getUpdateTime();
        queryWrapper.between(StringUtils.isNotNull(params.get("beginUpdateTime")) && StringUtils.isNotNull(params.get("endUpdateTime")), "update_time", params.get("beginUpdateTime"), params.get("endUpdateTime"));

        return queryWrapper;
    }

    @Override
    public List<FocusInterruptVo> convertVoList(List<FocusInterrupt> focusInterruptList) {
        if (StringUtils.isEmpty(focusInterruptList)) {
            return Collections.emptyList();
        }
        return focusInterruptList.stream().map(FocusInterruptVo::objToVo).collect(Collectors.toList());
    }

    /**
     * 导入干扰屏蔽数据
     *
     * @param focusInterruptList 干扰屏蔽数据列表
     * @param isUpdateSupport    是否更新支持，如果已存在，则进行更新数据
     * @param operName           操作用户
     * @return 结果
     */
    @Override
    public String importFocusInterruptData(List<FocusInterrupt> focusInterruptList, Boolean isUpdateSupport, String operName) {
        if (StringUtils.isNull(focusInterruptList) || focusInterruptList.size() == 0) {
            throw new ServiceException("导入干扰屏蔽数据不能为空！");
        }
        int successNum = 0;
        int failureNum = 0;
        StringBuilder successMsg = new StringBuilder();
        StringBuilder failureMsg = new StringBuilder();
        for (FocusInterrupt focusInterrupt : focusInterruptList) {
            try {
                // 验证是否存在这个干扰屏蔽
                Long id = focusInterrupt.getId();
                FocusInterrupt focusInterruptExist = null;
                if (StringUtils.isNotNull(id)) {
                    focusInterruptExist = focusInterruptMapper.selectFocusInterruptById(id);
                }
                if (StringUtils.isNull(focusInterruptExist)) {
                    BeanValidators.validateWithException(validator, focusInterrupt);
                    focusInterrupt.setCreateTime(DateUtils.getNowDate());
                    focusInterruptMapper.insertFocusInterrupt(focusInterrupt);
                    successNum++;
                    String idStr = StringUtils.isNotNull(id) ? id.toString() : "新记录";
                    successMsg.append("<br/>" + successNum + "、干扰屏蔽 " + idStr + " 导入成功");
                } else if (isUpdateSupport) {
                    BeanValidators.validateWithException(validator, focusInterrupt);
                    focusInterrupt.setUpdateTime(DateUtils.getNowDate());
                    focusInterruptMapper.updateFocusInterrupt(focusInterrupt);
                    successNum++;
                    successMsg.append("<br/>" + successNum + "、干扰屏蔽 " + id.toString() + " 更新成功");
                } else {
                    failureNum++;
                    String idStr = StringUtils.isNotNull(id) ? id.toString() : "未知";
                    failureMsg.append("<br/>" + failureNum + "、干扰屏蔽 " + idStr + " 已存在");
                }
            } catch (Exception e) {
                failureNum++;
                Long id = focusInterrupt.getId();
                String idStr = StringUtils.isNotNull(id) ? id.toString() : "未知";
                String msg = "<br/>" + failureNum + "、干扰屏蔽 " + idStr + " 导入失败：";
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
    public StatisticsVo statistics(Long userId) {
        List<StatisticsPo> statistics = focusInterruptMapper.statistics(userId);
        ArrayList<String> names = new ArrayList<>();
        ArrayList<Long> values = new ArrayList<>();
        for (StatisticsPo statisticsPo : statistics) {
            names.add(statisticsPo.getName());
            values.add(statisticsPo.getValue());
        }
        return new StatisticsVo(names, values);

    }

}
