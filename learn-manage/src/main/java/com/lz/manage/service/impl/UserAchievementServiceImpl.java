package com.lz.manage.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.lz.common.core.domain.entity.SysUser;
import com.lz.common.exception.ServiceException;
import com.lz.common.utils.StringUtils;
import com.lz.common.utils.bean.BeanValidators;
import com.lz.common.utils.spring.SpringUtils;
import com.lz.manage.mapper.UserAchievementMapper;
import com.lz.manage.model.domain.Achievement;
import com.lz.manage.model.domain.UserAchievement;
import com.lz.manage.model.dto.userAchievement.UserAchievementQuery;
import com.lz.manage.model.vo.userAchievement.UserAchievementVo;
import com.lz.manage.service.IAchievementService;
import com.lz.manage.service.IUserAchievementService;
import com.lz.system.service.ISysUserService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import javax.validation.Validator;
import java.util.*;
import java.util.stream.Collectors;

/**
 * 用户成就Service业务层处理
 *
 * @author ruoyi
 * @date 2025-12-17
 */
@Service
public class UserAchievementServiceImpl extends ServiceImpl<UserAchievementMapper, UserAchievement> implements IUserAchievementService {
    private static final Logger log = LoggerFactory.getLogger(UserAchievementServiceImpl.class);

    /**
     * 导入用户数据校验器
     */
    private static Validator validator;

    @Resource
    private UserAchievementMapper userAchievementMapper;

    @Resource
    private ISysUserService sysUserService;

    @Resource
    private IAchievementService achievementService;

    {
        validator = SpringUtils.getBean(Validator.class);
    }

    //region mybatis代码

    /**
     * 查询用户成就
     *
     * @param id 用户成就主键
     * @return 用户成就
     */
    @Override
    public UserAchievement selectUserAchievementById(Long id) {
        return userAchievementMapper.selectUserAchievementById(id);
    }

    /**
     * 查询用户成就列表
     *
     * @param userAchievement 用户成就
     * @return 用户成就
     */
    @Override
    public List<UserAchievement> selectUserAchievementList(UserAchievement userAchievement) {
        List<UserAchievement> userAchievements = userAchievementMapper.selectUserAchievementList(userAchievement);
        for (UserAchievement info : userAchievements) {
            SysUser sysUser = sysUserService.selectUserById(info.getUserId());
            if (StringUtils.isNotNull(sysUser)) {
                info.setUserName(sysUser.getUserName());
            }
            Achievement achievement = achievementService.selectAchievementById(info.getAchievementId());
            if (StringUtils.isNotNull(achievement)) {
                info.setAchievementName(achievement.getTitle());
            }
        }
        return userAchievements;
    }

    /**
     * 新增用户成就
     *
     * @param userAchievement 用户成就
     * @return 结果
     */
    @Override
    public int insertUserAchievement(UserAchievement userAchievement) {
        initData(userAchievement);
        return userAchievementMapper.insertUserAchievement(userAchievement);
    }

    private void initData(UserAchievement userAchievement) {
        SysUser sysUser = sysUserService.selectUserById(userAchievement.getUserId());
        if (StringUtils.isNull(sysUser)) {
            throw new ServiceException("用户不存在");
        }
        Achievement achievement = achievementService.selectAchievementById(userAchievement.getAchievementId());
        if (StringUtils.isNull(achievement)) {
            throw new ServiceException("成就不存在");
        }
    }

    /**
     * 修改用户成就
     *
     * @param userAchievement 用户成就
     * @return 结果
     */
    @Override
    public int updateUserAchievement(UserAchievement userAchievement) {
        return userAchievementMapper.updateUserAchievement(userAchievement);
    }

    /**
     * 批量删除用户成就
     *
     * @param ids 需要删除的用户成就主键
     * @return 结果
     */
    @Override
    public int deleteUserAchievementByIds(Long[] ids) {
        return userAchievementMapper.deleteUserAchievementByIds(ids);
    }

    /**
     * 删除用户成就信息
     *
     * @param id 用户成就主键
     * @return 结果
     */
    @Override
    public int deleteUserAchievementById(Long id) {
        return userAchievementMapper.deleteUserAchievementById(id);
    }

    //endregion
    @Override
    public QueryWrapper<UserAchievement> getQueryWrapper(UserAchievementQuery userAchievementQuery) {
        QueryWrapper<UserAchievement> queryWrapper = new QueryWrapper<>();
        //如果不使用params可以删除
        Map<String, Object> params = userAchievementQuery.getParams();
        if (StringUtils.isNull(params)) {
            params = new HashMap<>();
        }
        Long id = userAchievementQuery.getId();
        queryWrapper.eq(StringUtils.isNotNull(id), "id", id);

        Long userId = userAchievementQuery.getUserId();
        queryWrapper.eq(StringUtils.isNotNull(userId), "user_id", userId);

        Long achievementId = userAchievementQuery.getAchievementId();
        queryWrapper.eq(StringUtils.isNotNull(achievementId), "achievement_id", achievementId);

        Date unlockTime = userAchievementQuery.getUnlockTime();
        queryWrapper.between(StringUtils.isNotNull(params.get("beginUnlockTime")) && StringUtils.isNotNull(params.get("endUnlockTime")), "unlock_time", params.get("beginUnlockTime"), params.get("endUnlockTime"));

        return queryWrapper;
    }

    @Override
    public List<UserAchievementVo> convertVoList(List<UserAchievement> userAchievementList) {
        if (StringUtils.isEmpty(userAchievementList)) {
            return Collections.emptyList();
        }
        return userAchievementList.stream().map(UserAchievementVo::objToVo).collect(Collectors.toList());
    }

    /**
     * 导入用户成就数据
     *
     * @param userAchievementList 用户成就数据列表
     * @param isUpdateSupport     是否更新支持，如果已存在，则进行更新数据
     * @param operName            操作用户
     * @return 结果
     */
    @Override
    public String importUserAchievementData(List<UserAchievement> userAchievementList, Boolean isUpdateSupport, String operName) {
        if (StringUtils.isNull(userAchievementList) || userAchievementList.size() == 0) {
            throw new ServiceException("导入用户成就数据不能为空！");
        }
        int successNum = 0;
        int failureNum = 0;
        StringBuilder successMsg = new StringBuilder();
        StringBuilder failureMsg = new StringBuilder();
        for (UserAchievement userAchievement : userAchievementList) {
            try {
                // 验证是否存在这个用户成就
                Long id = userAchievement.getId();
                UserAchievement userAchievementExist = null;
                if (StringUtils.isNotNull(id)) {
                    userAchievementExist = userAchievementMapper.selectUserAchievementById(id);
                }
                if (StringUtils.isNull(userAchievementExist)) {
                    BeanValidators.validateWithException(validator, userAchievement);
                    userAchievementMapper.insertUserAchievement(userAchievement);
                    successNum++;
                    String idStr = StringUtils.isNotNull(id) ? id.toString() : "新记录";
                    successMsg.append("<br/>" + successNum + "、用户成就 " + idStr + " 导入成功");
                } else if (isUpdateSupport) {
                    BeanValidators.validateWithException(validator, userAchievement);
                    userAchievementMapper.updateUserAchievement(userAchievement);
                    successNum++;
                    successMsg.append("<br/>" + successNum + "、用户成就 " + id.toString() + " 更新成功");
                } else {
                    failureNum++;
                    String idStr = StringUtils.isNotNull(id) ? id.toString() : "未知";
                    failureMsg.append("<br/>" + failureNum + "、用户成就 " + idStr + " 已存在");
                }
            } catch (Exception e) {
                failureNum++;
                Long id = userAchievement.getId();
                String idStr = StringUtils.isNotNull(id) ? id.toString() : "未知";
                String msg = "<br/>" + failureNum + "、用户成就 " + idStr + " 导入失败：";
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
