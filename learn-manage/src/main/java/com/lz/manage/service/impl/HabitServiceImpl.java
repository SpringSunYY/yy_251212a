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
import com.lz.manage.mapper.HabitMapper;
import com.lz.manage.model.domain.Habit;
import com.lz.manage.model.dto.habit.HabitQuery;
import com.lz.manage.model.vo.habit.HabitVo;
import com.lz.manage.service.IHabitService;
import com.lz.system.service.ISysUserService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import javax.validation.Validator;
import java.util.*;
import java.util.stream.Collectors;

/**
 * 习惯Service业务层处理
 *
 * @author ruoyi
 * @date 2025-12-17
 */
@Service
public class HabitServiceImpl extends ServiceImpl<HabitMapper, Habit> implements IHabitService {
    private static final Logger log = LoggerFactory.getLogger(HabitServiceImpl.class);

    /**
     * 导入用户数据校验器
     */
    private static Validator validator;

    @Resource
    private HabitMapper habitMapper;

    @Resource
    private ISysUserService sysUserService;

    {
        validator = SpringUtils.getBean(Validator.class);
    }

    //region mybatis代码

    /**
     * 查询习惯
     *
     * @param id 习惯主键
     * @return 习惯
     */
    @Override
    public Habit selectHabitById(Long id) {
        return habitMapper.selectHabitById(id);
    }

    /**
     * 查询习惯列表
     *
     * @param habit 习惯
     * @return 习惯
     */
    @DataScope(deptAlias = "tb_habit", userAlias = "tb_habit")
    @Override
    public List<Habit> selectHabitList(Habit habit) {
        List<Habit> habits = habitMapper.selectHabitList(habit);
        for (Habit info : habits) {
            SysUser sysUser = sysUserService.selectUserById(info.getUserId());
            if (StringUtils.isNotNull(sysUser)) {
                info.setUserName(sysUser.getUserName());
            }
        }
        return habits;
    }

    /**
     * 新增习惯
     *
     * @param habit 习惯
     * @return 结果
     */
    @Override
    public int insertHabit(Habit habit) {
        habit.setFrequency(0L);
        habit.setUserId(SecurityUtils.getUserId());
        habit.setCreateTime(DateUtils.getNowDate());
        return habitMapper.insertHabit(habit);
    }

    /**
     * 修改习惯
     *
     * @param habit 习惯
     * @return 结果
     */
    @Override
    public int updateHabit(Habit habit) {
        habit.setUpdateTime(DateUtils.getNowDate());
        return habitMapper.updateHabit(habit);
    }

    /**
     * 批量删除习惯
     *
     * @param ids 需要删除的习惯主键
     * @return 结果
     */
    @Override
    public int deleteHabitByIds(Long[] ids) {
        return habitMapper.deleteHabitByIds(ids);
    }

    /**
     * 删除习惯信息
     *
     * @param id 习惯主键
     * @return 结果
     */
    @Override
    public int deleteHabitById(Long id) {
        return habitMapper.deleteHabitById(id);
    }

    //endregion
    @Override
    public QueryWrapper<Habit> getQueryWrapper(HabitQuery habitQuery) {
        QueryWrapper<Habit> queryWrapper = new QueryWrapper<>();
        //如果不使用params可以删除
        Map<String, Object> params = habitQuery.getParams();
        if (StringUtils.isNull(params)) {
            params = new HashMap<>();
        }
        Long id = habitQuery.getId();
        queryWrapper.eq(StringUtils.isNotNull(id), "id", id);

        String name = habitQuery.getName();
        queryWrapper.like(StringUtils.isNotEmpty(name), "name", name);

        String status = habitQuery.getStatus();
        queryWrapper.eq(StringUtils.isNotEmpty(status), "status", status);

        Date createTime = habitQuery.getCreateTime();
        queryWrapper.between(StringUtils.isNotNull(params.get("beginCreateTime")) && StringUtils.isNotNull(params.get("endCreateTime")), "create_time", params.get("beginCreateTime"), params.get("endCreateTime"));

        Date updateTime = habitQuery.getUpdateTime();
        queryWrapper.between(StringUtils.isNotNull(params.get("beginUpdateTime")) && StringUtils.isNotNull(params.get("endUpdateTime")), "update_time", params.get("beginUpdateTime"), params.get("endUpdateTime"));

        return queryWrapper;
    }

    @Override
    public List<HabitVo> convertVoList(List<Habit> habitList) {
        if (StringUtils.isEmpty(habitList)) {
            return Collections.emptyList();
        }
        return habitList.stream().map(HabitVo::objToVo).collect(Collectors.toList());
    }

    /**
     * 导入习惯数据
     *
     * @param habitList       习惯数据列表
     * @param isUpdateSupport 是否更新支持，如果已存在，则进行更新数据
     * @param operName        操作用户
     * @return 结果
     */
    @Override
    public String importHabitData(List<Habit> habitList, Boolean isUpdateSupport, String operName) {
        if (StringUtils.isNull(habitList) || habitList.size() == 0) {
            throw new ServiceException("导入习惯数据不能为空！");
        }
        int successNum = 0;
        int failureNum = 0;
        StringBuilder successMsg = new StringBuilder();
        StringBuilder failureMsg = new StringBuilder();
        for (Habit habit : habitList) {
            try {
                // 验证是否存在这个习惯
                Long id = habit.getId();
                Habit habitExist = null;
                if (StringUtils.isNotNull(id)) {
                    habitExist = habitMapper.selectHabitById(id);
                }
                if (StringUtils.isNull(habitExist)) {
                    BeanValidators.validateWithException(validator, habit);
                    habit.setCreateTime(DateUtils.getNowDate());
                    habitMapper.insertHabit(habit);
                    successNum++;
                    String idStr = StringUtils.isNotNull(id) ? id.toString() : "新记录";
                    successMsg.append("<br/>" + successNum + "、习惯 " + idStr + " 导入成功");
                } else if (isUpdateSupport) {
                    BeanValidators.validateWithException(validator, habit);
                    habit.setUpdateTime(DateUtils.getNowDate());
                    habitMapper.updateHabit(habit);
                    successNum++;
                    successMsg.append("<br/>" + successNum + "、习惯 " + id.toString() + " 更新成功");
                } else {
                    failureNum++;
                    String idStr = StringUtils.isNotNull(id) ? id.toString() : "未知";
                    failureMsg.append("<br/>" + failureNum + "、习惯 " + idStr + " 已存在");
                }
            } catch (Exception e) {
                failureNum++;
                Long id = habit.getId();
                String idStr = StringUtils.isNotNull(id) ? id.toString() : "未知";
                String msg = "<br/>" + failureNum + "、习惯 " + idStr + " 导入失败：";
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
