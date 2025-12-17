package com.lz.manage.service.impl;

import java.util.*;
import java.util.List;
import java.util.Map;
import java.util.HashMap;
import java.util.stream.Collectors;
import javax.validation.Validator;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import com.lz.common.utils.StringUtils;
import com.lz.common.exception.ServiceException;
import com.lz.common.utils.bean.BeanValidators;
import com.lz.common.utils.spring.SpringUtils;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.lz.common.utils.DateUtils;
import javax.annotation.Resource;
import org.springframework.stereotype.Service;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.lz.manage.mapper.AchievementMapper;
import com.lz.manage.model.domain.Achievement;
import com.lz.manage.service.IAchievementService;
import com.lz.manage.model.dto.achievement.AchievementQuery;
import com.lz.manage.model.vo.achievement.AchievementVo;

/**
 * 成就定义Service业务层处理
 *
 * @author YY
 * @date 2025-12-17
 */
@Service
public class AchievementServiceImpl extends ServiceImpl<AchievementMapper, Achievement> implements IAchievementService
{
    private static final Logger log = LoggerFactory.getLogger(AchievementServiceImpl.class);

    /** 导入用户数据校验器 */
    private static Validator validator;

    @Resource
    private AchievementMapper achievementMapper;

    {
        validator = SpringUtils.getBean(Validator.class);
    }

    //region mybatis代码
    /**
     * 查询成就定义
     *
     * @param id 成就定义主键
     * @return 成就定义
     */
    @Override
    public Achievement selectAchievementById(Long id)
    {
        return achievementMapper.selectAchievementById(id);
    }

    /**
     * 查询成就定义列表
     *
     * @param achievement 成就定义
     * @return 成就定义
     */
    @Override
    public List<Achievement> selectAchievementList(Achievement achievement)
    {
        return achievementMapper.selectAchievementList(achievement);
    }

    /**
     * 新增成就定义
     *
     * @param achievement 成就定义
     * @return 结果
     */
    @Override
    public int insertAchievement(Achievement achievement)
    {
        achievement.setCreateTime(DateUtils.getNowDate());
        return achievementMapper.insertAchievement(achievement);
    }

    /**
     * 修改成就定义
     *
     * @param achievement 成就定义
     * @return 结果
     */
    @Override
    public int updateAchievement(Achievement achievement)
    {
        achievement.setUpdateTime(DateUtils.getNowDate());
        return achievementMapper.updateAchievement(achievement);
    }

    /**
     * 批量删除成就定义
     *
     * @param ids 需要删除的成就定义主键
     * @return 结果
     */
    @Override
    public int deleteAchievementByIds(Long[] ids)
    {
        return achievementMapper.deleteAchievementByIds(ids);
    }

    /**
     * 删除成就定义信息
     *
     * @param id 成就定义主键
     * @return 结果
     */
    @Override
    public int deleteAchievementById(Long id)
    {
        return achievementMapper.deleteAchievementById(id);
    }
    //endregion
    @Override
    public QueryWrapper<Achievement> getQueryWrapper(AchievementQuery achievementQuery){
        QueryWrapper<Achievement> queryWrapper = new QueryWrapper<>();
        //如果不使用params可以删除
        Map<String, Object> params = achievementQuery.getParams();
        if (StringUtils.isNull(params)) {
            params = new HashMap<>();
        }
        Long id = achievementQuery.getId();
        queryWrapper.eq( StringUtils.isNotNull(id),"id",id);

        String title = achievementQuery.getTitle();
        queryWrapper.like(StringUtils.isNotEmpty(title) ,"title",title);

        Date createTime = achievementQuery.getCreateTime();
        queryWrapper.between(StringUtils.isNotNull(params.get("beginCreateTime"))&&StringUtils.isNotNull(params.get("endCreateTime")),"create_time",params.get("beginCreateTime"),params.get("endCreateTime"));

        Date updateTime = achievementQuery.getUpdateTime();
        queryWrapper.between(StringUtils.isNotNull(params.get("beginUpdateTime"))&&StringUtils.isNotNull(params.get("endUpdateTime")),"update_time",params.get("beginUpdateTime"),params.get("endUpdateTime"));

        return queryWrapper;
    }

    @Override
    public List<AchievementVo> convertVoList(List<Achievement> achievementList) {
        if (StringUtils.isEmpty(achievementList)) {
            return Collections.emptyList();
        }
        return achievementList.stream().map(AchievementVo::objToVo).collect(Collectors.toList());
    }

    /**
     * 导入成就定义数据
     *
     * @param achievementList 成就定义数据列表
     * @param isUpdateSupport 是否更新支持，如果已存在，则进行更新数据
     * @param operName 操作用户
     * @return 结果
     */
    @Override
    public String importAchievementData(List<Achievement> achievementList, Boolean isUpdateSupport, String operName)
    {
        if (StringUtils.isNull(achievementList) || achievementList.size() == 0)
        {
            throw new ServiceException("导入成就定义数据不能为空！");
        }
        int successNum = 0;
        int failureNum = 0;
        StringBuilder successMsg = new StringBuilder();
        StringBuilder failureMsg = new StringBuilder();
        for (Achievement achievement : achievementList)
        {
            try
            {
                // 验证是否存在这个成就定义
                Long id = achievement.getId();
                Achievement achievementExist = null;
                if (StringUtils.isNotNull(id))
                {
                    achievementExist = achievementMapper.selectAchievementById(id);
                }
                if (StringUtils.isNull(achievementExist))
                {
                    BeanValidators.validateWithException(validator, achievement);
                    achievement.setCreateTime(DateUtils.getNowDate());
                    achievementMapper.insertAchievement(achievement);
                    successNum++;
                    String idStr = StringUtils.isNotNull(id) ? id.toString() : "新记录";
                    successMsg.append("<br/>" + successNum + "、成就定义 " + idStr + " 导入成功");
                }
                else if (isUpdateSupport)
                {
                    BeanValidators.validateWithException(validator, achievement);
                    achievement.setUpdateTime(DateUtils.getNowDate());
                    achievementMapper.updateAchievement(achievement);
                    successNum++;
                    successMsg.append("<br/>" + successNum + "、成就定义 " + id.toString() + " 更新成功");
                }
                else
                {
                    failureNum++;
                    String idStr = StringUtils.isNotNull(id) ? id.toString() : "未知";
                    failureMsg.append("<br/>" + failureNum + "、成就定义 " + idStr + " 已存在");
                }
            }
            catch (Exception e)
            {
                failureNum++;
                Long id = achievement.getId();
                String idStr = StringUtils.isNotNull(id) ? id.toString() : "未知";
                String msg = "<br/>" + failureNum + "、成就定义 " + idStr + " 导入失败：";
                failureMsg.append(msg + e.getMessage());
                log.error(msg, e);
            }
        }
        if (failureNum > 0)
        {
            failureMsg.insert(0, "很抱歉，导入失败！共 " + failureNum + " 条数据格式不正确，错误如下：");
            throw new ServiceException(failureMsg.toString());
        }
        else
        {
            successMsg.insert(0, "恭喜您，数据已全部导入成功！共 " + successNum + " 条，数据如下：");
        }
        return successMsg.toString();
    }

}
