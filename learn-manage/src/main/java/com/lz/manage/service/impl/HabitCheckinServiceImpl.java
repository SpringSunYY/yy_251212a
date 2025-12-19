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
import com.lz.manage.mapper.HabitCheckinMapper;
import com.lz.manage.model.domain.Habit;
import com.lz.manage.model.domain.HabitCheckin;
import com.lz.manage.model.dto.habitCheckin.HabitCheckinQuery;
import com.lz.manage.model.enums.LearnStatusEnum;
import com.lz.manage.model.vo.habitCheckin.HabitCheckinVo;
import com.lz.manage.service.IHabitCheckinService;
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
 * 习惯打卡Service业务层处理
 *
 * @author ruoyi
 * @date 2025-12-17
 */
@Service
public class HabitCheckinServiceImpl extends ServiceImpl<HabitCheckinMapper, HabitCheckin> implements IHabitCheckinService {
    private static final Logger log = LoggerFactory.getLogger(HabitCheckinServiceImpl.class);

    /**
     * 导入用户数据校验器
     */
    private static Validator validator;

    @Resource
    private HabitCheckinMapper habitCheckinMapper;

    @Resource
    private ISysUserService sysUserService;

    @Resource
    private IHabitService habitService;

    {
        validator = SpringUtils.getBean(Validator.class);
    }

    //region mybatis代码

    /**
     * 查询习惯打卡
     *
     * @param id 习惯打卡主键
     * @return 习惯打卡
     */
    @Override
    public HabitCheckin selectHabitCheckinById(Long id) {
        return habitCheckinMapper.selectHabitCheckinById(id);
    }

    /**
     * 查询习惯打卡列表
     *
     * @param habitCheckin 习惯打卡
     * @return 习惯打卡
     */
    @DataScope(deptAlias = "tb_habit_checkin", userAlias = "tb_habit_checkin")
    @Override
    public List<HabitCheckin> selectHabitCheckinList(HabitCheckin habitCheckin) {
        List<HabitCheckin> habitCheckins = habitCheckinMapper.selectHabitCheckinList(habitCheckin);
        for (HabitCheckin info : habitCheckins) {
            SysUser sysUser = sysUserService.selectUserById(info.getUserId());
            if (StringUtils.isNotNull(sysUser)) {
                info.setUserName(sysUser.getUserName());
            }
            Habit habit = habitService.selectHabitById(info.getHabitId());
            if (StringUtils.isNotNull(habit)) {
                info.setHabitName(habit.getName());
            }
        }
        return habitCheckins;
    }

    /**
     * 新增习惯打卡
     *
     * @param habitCheckin 习惯打卡
     * @return 结果
     */
    @Override
    public int insertHabitCheckin(HabitCheckin habitCheckin) {
        initData(habitCheckin);
        habitCheckin.setUserId(SecurityUtils.getUserId());
        habitCheckin.setCreateTime(DateUtils.getNowDate());
        return habitCheckinMapper.insertHabitCheckin(habitCheckin);
    }

    private void initData(HabitCheckin habitCheckin) {
        Habit habit = habitService.selectHabitById(habitCheckin.getHabitId());
        if (StringUtils.isNull(habit)) {
            throw new ServiceException("习惯不存在");
        }
        if (habit.getStatus().equals(LearnStatusEnum.LEARN_STATUS_1.getValue())) {
            throw new ServiceException("该习惯已结束");
        }
        habit.setFrequency(habit.getFrequency() + 1);
        habitService.updateHabit(habit);
    }

    /**
     * 修改习惯打卡
     *
     * @param habitCheckin 习惯打卡
     * @return 结果
     */
    @Override
    public int updateHabitCheckin(HabitCheckin habitCheckin) {
        return habitCheckinMapper.updateHabitCheckin(habitCheckin);
    }

    /**
     * 批量删除习惯打卡
     *
     * @param ids 需要删除的习惯打卡主键
     * @return 结果
     */
    @Override
    public int deleteHabitCheckinByIds(Long[] ids) {
        return habitCheckinMapper.deleteHabitCheckinByIds(ids);
    }

    /**
     * 删除习惯打卡信息
     *
     * @param id 习惯打卡主键
     * @return 结果
     */
    @Override
    public int deleteHabitCheckinById(Long id) {
        return habitCheckinMapper.deleteHabitCheckinById(id);
    }

    //endregion
    @Override
    public QueryWrapper<HabitCheckin> getQueryWrapper(HabitCheckinQuery habitCheckinQuery) {
        QueryWrapper<HabitCheckin> queryWrapper = new QueryWrapper<>();
        //如果不使用params可以删除
        Map<String, Object> params = habitCheckinQuery.getParams();
        if (StringUtils.isNull(params)) {
            params = new HashMap<>();
        }
        Long id = habitCheckinQuery.getId();
        queryWrapper.eq(StringUtils.isNotNull(id), "id", id);

        Long habitId = habitCheckinQuery.getHabitId();
        queryWrapper.eq(StringUtils.isNotNull(habitId), "habit_id", habitId);

        String title = habitCheckinQuery.getTitle();
        queryWrapper.like(StringUtils.isNotEmpty(title), "title", title);

        Date checkinDate = habitCheckinQuery.getCheckinDate();
        queryWrapper.between(StringUtils.isNotNull(params.get("beginCheckinDate")) && StringUtils.isNotNull(params.get("endCheckinDate")), "checkin_date", params.get("beginCheckinDate"), params.get("endCheckinDate"));

        Date createTime = habitCheckinQuery.getCreateTime();
        queryWrapper.between(StringUtils.isNotNull(params.get("beginCreateTime")) && StringUtils.isNotNull(params.get("endCreateTime")), "create_time", params.get("beginCreateTime"), params.get("endCreateTime"));

        return queryWrapper;
    }

    @Override
    public List<HabitCheckinVo> convertVoList(List<HabitCheckin> habitCheckinList) {
        if (StringUtils.isEmpty(habitCheckinList)) {
            return Collections.emptyList();
        }
        return habitCheckinList.stream().map(HabitCheckinVo::objToVo).collect(Collectors.toList());
    }

    /**
     * 导入习惯打卡数据
     *
     * @param habitCheckinList 习惯打卡数据列表
     * @param isUpdateSupport  是否更新支持，如果已存在，则进行更新数据
     * @param operName         操作用户
     * @return 结果
     */
    @Override
    public String importHabitCheckinData(List<HabitCheckin> habitCheckinList, Boolean isUpdateSupport, String operName) {
        if (StringUtils.isNull(habitCheckinList) || habitCheckinList.size() == 0) {
            throw new ServiceException("导入习惯打卡数据不能为空！");
        }
        int successNum = 0;
        int failureNum = 0;
        StringBuilder successMsg = new StringBuilder();
        StringBuilder failureMsg = new StringBuilder();
        for (HabitCheckin habitCheckin : habitCheckinList) {
            try {
                // 验证是否存在这个习惯打卡
                Long id = habitCheckin.getId();
                HabitCheckin habitCheckinExist = null;
                if (StringUtils.isNotNull(id)) {
                    habitCheckinExist = habitCheckinMapper.selectHabitCheckinById(id);
                }
                if (StringUtils.isNull(habitCheckinExist)) {
                    BeanValidators.validateWithException(validator, habitCheckin);
                    habitCheckin.setCreateTime(DateUtils.getNowDate());
                    habitCheckinMapper.insertHabitCheckin(habitCheckin);
                    successNum++;
                    String idStr = StringUtils.isNotNull(id) ? id.toString() : "新记录";
                    successMsg.append("<br/>" + successNum + "、习惯打卡 " + idStr + " 导入成功");
                } else if (isUpdateSupport) {
                    BeanValidators.validateWithException(validator, habitCheckin);
                    habitCheckinMapper.updateHabitCheckin(habitCheckin);
                    successNum++;
                    successMsg.append("<br/>" + successNum + "、习惯打卡 " + id.toString() + " 更新成功");
                } else {
                    failureNum++;
                    String idStr = StringUtils.isNotNull(id) ? id.toString() : "未知";
                    failureMsg.append("<br/>" + failureNum + "、习惯打卡 " + idStr + " 已存在");
                }
            } catch (Exception e) {
                failureNum++;
                Long id = habitCheckin.getId();
                String idStr = StringUtils.isNotNull(id) ? id.toString() : "未知";
                String msg = "<br/>" + failureNum + "、习惯打卡 " + idStr + " 导入失败：";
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
