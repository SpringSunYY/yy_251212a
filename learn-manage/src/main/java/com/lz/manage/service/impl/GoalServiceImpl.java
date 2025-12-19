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
import com.lz.manage.mapper.GoalMapper;
import com.lz.manage.model.domain.Goal;
import com.lz.manage.model.dto.goal.GoalQuery;
import com.lz.manage.model.vo.goal.GoalVo;
import com.lz.manage.service.IGoalService;
import com.lz.system.service.ISysUserService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import javax.validation.Validator;
import java.util.*;
import java.util.stream.Collectors;

/**
 * 目标Service业务层处理
 *
 * @author ruoyi
 * @date 2025-12-17
 */
@Service
public class GoalServiceImpl extends ServiceImpl<GoalMapper, Goal> implements IGoalService {
    private static final Logger log = LoggerFactory.getLogger(GoalServiceImpl.class);

    /**
     * 导入用户数据校验器
     */
    private static Validator validator;

    @Resource
    private GoalMapper goalMapper;

    @Resource
    private ISysUserService sysUserService;

    {
        validator = SpringUtils.getBean(Validator.class);
    }

    //region mybatis代码

    /**
     * 查询目标
     *
     * @param id 目标主键
     * @return 目标
     */
    @Override
    public Goal selectGoalById(Long id) {
        return goalMapper.selectGoalById(id);
    }

    /**
     * 查询目标列表
     *
     * @param goal 目标
     * @return 目标
     */
    @DataScope(deptAlias = "tb_goal", userAlias = "tb_goal")
    @Override
    public List<Goal> selectGoalList(Goal goal) {
        List<Goal> goals = goalMapper.selectGoalList(goal);
        for (Goal info : goals) {
            SysUser sysUser = sysUserService.selectUserById(info.getUserId());
            if (StringUtils.isNotNull(sysUser)) {
                info.setUserName(sysUser.getUserName());
            }
        }
        return goals;
    }

    /**
     * 新增目标
     *
     * @param goal 目标
     * @return 结果
     */
    @Override
    public int insertGoal(Goal goal) {
        goal.setUserId(SecurityUtils.getUserId());
        goal.setCreateTime(DateUtils.getNowDate());
        return goalMapper.insertGoal(goal);
    }

    /**
     * 修改目标
     *
     * @param goal 目标
     * @return 结果
     */
    @Override
    public int updateGoal(Goal goal) {
        goal.setUpdateTime(DateUtils.getNowDate());
        return goalMapper.updateGoal(goal);
    }

    /**
     * 批量删除目标
     *
     * @param ids 需要删除的目标主键
     * @return 结果
     */
    @Override
    public int deleteGoalByIds(Long[] ids) {
        return goalMapper.deleteGoalByIds(ids);
    }

    /**
     * 删除目标信息
     *
     * @param id 目标主键
     * @return 结果
     */
    @Override
    public int deleteGoalById(Long id) {
        return goalMapper.deleteGoalById(id);
    }

    //endregion
    @Override
    public QueryWrapper<Goal> getQueryWrapper(GoalQuery goalQuery) {
        QueryWrapper<Goal> queryWrapper = new QueryWrapper<>();
        //如果不使用params可以删除
        Map<String, Object> params = goalQuery.getParams();
        if (StringUtils.isNull(params)) {
            params = new HashMap<>();
        }
        Long id = goalQuery.getId();
        queryWrapper.eq(StringUtils.isNotNull(id), "id", id);

        String title = goalQuery.getTitle();
        queryWrapper.like(StringUtils.isNotEmpty(title), "title", title);

        String status = goalQuery.getStatus();
        queryWrapper.eq(StringUtils.isNotNull(status), "status", status);

        Date createTime = goalQuery.getCreateTime();
        queryWrapper.between(StringUtils.isNotNull(params.get("beginCreateTime")) && StringUtils.isNotNull(params.get("endCreateTime")), "create_time", params.get("beginCreateTime"), params.get("endCreateTime"));

        Date updateTime = goalQuery.getUpdateTime();
        queryWrapper.between(StringUtils.isNotNull(params.get("beginUpdateTime")) && StringUtils.isNotNull(params.get("endUpdateTime")), "update_time", params.get("beginUpdateTime"), params.get("endUpdateTime"));

        return queryWrapper;
    }

    @Override
    public List<GoalVo> convertVoList(List<Goal> goalList) {
        if (StringUtils.isEmpty(goalList)) {
            return Collections.emptyList();
        }
        return goalList.stream().map(GoalVo::objToVo).collect(Collectors.toList());
    }

    /**
     * 导入目标数据
     *
     * @param goalList        目标数据列表
     * @param isUpdateSupport 是否更新支持，如果已存在，则进行更新数据
     * @param operName        操作用户
     * @return 结果
     */
    @Override
    public String importGoalData(List<Goal> goalList, Boolean isUpdateSupport, String operName) {
        if (StringUtils.isNull(goalList) || goalList.size() == 0) {
            throw new ServiceException("导入目标数据不能为空！");
        }
        int successNum = 0;
        int failureNum = 0;
        StringBuilder successMsg = new StringBuilder();
        StringBuilder failureMsg = new StringBuilder();
        for (Goal goal : goalList) {
            try {
                // 验证是否存在这个目标
                Long id = goal.getId();
                Goal goalExist = null;
                if (StringUtils.isNotNull(id)) {
                    goalExist = goalMapper.selectGoalById(id);
                }
                if (StringUtils.isNull(goalExist)) {
                    BeanValidators.validateWithException(validator, goal);
                    goal.setCreateTime(DateUtils.getNowDate());
                    goalMapper.insertGoal(goal);
                    successNum++;
                    String idStr = StringUtils.isNotNull(id) ? id.toString() : "新记录";
                    successMsg.append("<br/>" + successNum + "、目标 " + idStr + " 导入成功");
                } else if (isUpdateSupport) {
                    BeanValidators.validateWithException(validator, goal);
                    goal.setUpdateTime(DateUtils.getNowDate());
                    goalMapper.updateGoal(goal);
                    successNum++;
                    successMsg.append("<br/>" + successNum + "、目标 " + id.toString() + " 更新成功");
                } else {
                    failureNum++;
                    String idStr = StringUtils.isNotNull(id) ? id.toString() : "未知";
                    failureMsg.append("<br/>" + failureNum + "、目标 " + idStr + " 已存在");
                }
            } catch (Exception e) {
                failureNum++;
                Long id = goal.getId();
                String idStr = StringUtils.isNotNull(id) ? id.toString() : "未知";
                String msg = "<br/>" + failureNum + "、目标 " + idStr + " 导入失败：";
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
