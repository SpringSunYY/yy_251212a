package com.lz.manage.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.lz.common.core.domain.entity.SysUser;
import com.lz.common.exception.ServiceException;
import com.lz.common.utils.DateUtils;
import com.lz.common.utils.SecurityUtils;
import com.lz.common.utils.StringUtils;
import com.lz.common.utils.bean.BeanValidators;
import com.lz.common.utils.spring.SpringUtils;
import com.lz.manage.mapper.TeamCheckinMapper;
import com.lz.manage.mapper.TeamMapper;
import com.lz.manage.mapper.TeamMembersMapper;
import com.lz.manage.model.domain.Team;
import com.lz.manage.model.domain.TeamCheckin;
import com.lz.manage.model.domain.TeamMembers;
import com.lz.manage.model.dto.teamCheckin.TeamCheckinQuery;
import com.lz.manage.model.vo.teamCheckin.TeamCheckinVo;
import com.lz.manage.service.ITeamCheckinService;
import com.lz.system.service.ISysUserService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import javax.validation.Validator;
import java.util.*;
import java.util.stream.Collectors;

/**
 * 组队打卡Service业务层处理
 *
 * @author ruoyi
 * @date 2025-12-17
 */
@Service
public class TeamCheckinServiceImpl extends ServiceImpl<TeamCheckinMapper, TeamCheckin> implements ITeamCheckinService {
    private static final Logger log = LoggerFactory.getLogger(TeamCheckinServiceImpl.class);

    /**
     * 导入用户数据校验器
     */
    private static Validator validator;

    @Resource
    private TeamCheckinMapper teamCheckinMapper;

    @Resource
    private ISysUserService sysUserService;

    @Resource
    private TeamMembersMapper teamMembersMapper;

    @Resource
    private TeamMapper teamMapper;

    {
        validator = SpringUtils.getBean(Validator.class);
    }

    //region mybatis代码

    /**
     * 查询组队打卡
     *
     * @param id 组队打卡主键
     * @return 组队打卡
     */
    @Override
    public TeamCheckin selectTeamCheckinById(Long id) {
        return teamCheckinMapper.selectTeamCheckinById(id);
    }

    /**
     * 查询组队打卡列表
     *
     * @param teamCheckin 组队打卡
     * @return 组队打卡
     */
    @Override
    public List<TeamCheckin> selectTeamCheckinList(TeamCheckin teamCheckin) {
        List<TeamCheckin> teamCheckins = teamCheckinMapper.selectTeamCheckinList(teamCheckin);
        for (TeamCheckin info : teamCheckins) {
            SysUser sysUser = sysUserService.selectUserById(info.getUserId());
            if (StringUtils.isNotNull(sysUser)) {
                info.setUserName(sysUser.getUserName());
            }
            Team team = teamMapper.selectTeamById(info.getTeamId());
            if (StringUtils.isNotNull(team)) {
                info.setTeamName(team.getName());
            }
        }
        return teamCheckins;
    }

    /**
     * 新增组队打卡
     *
     * @param teamCheckin 组队打卡
     * @return 结果
     */
    @Override
    public int insertTeamCheckin(TeamCheckin teamCheckin) {
        teamCheckin.setUserId(SecurityUtils.getUserId());
        //先查询改队伍是否存在
        Team team = teamMapper.selectTeamById(teamCheckin.getTeamId());
        if (StringUtils.isNull(team)) {
            throw new ServiceException("该队伍不存在");
        }
        //再查询该用户是否是该队伍的成员
        TeamMembers teamMembers = new TeamMembers();
        teamMembers.setTeamId(teamCheckin.getTeamId());
        teamMembers.setUserId(teamCheckin.getUserId());
        List<TeamMembers> members = teamMembersMapper.selectTeamMembersList(teamMembers);
        if (StringUtils.isEmpty(members)) {
            throw new ServiceException("您不是该队伍的成员");
        }
        teamCheckin.setCreateTime(DateUtils.getNowDate());
        return teamCheckinMapper.insertTeamCheckin(teamCheckin);
    }

    /**
     * 修改组队打卡
     *
     * @param teamCheckin 组队打卡
     * @return 结果
     */
    @Override
    public int updateTeamCheckin(TeamCheckin teamCheckin) {
        checkTeamPre(teamCheckin.getId());
        teamCheckin.setUpdateTime(DateUtils.getNowDate());
        return teamCheckinMapper.updateTeamCheckin(teamCheckin);
    }

    private void checkTeamPre(Long id) {
        TeamCheckin team = teamCheckinMapper.selectTeamCheckinById(id);
        if (StringUtils.isNull(team)) {
            throw new ServiceException("该队伍不存在");
        }
        if (!SecurityUtils.hasPermi("manage:team:all") && !SecurityUtils.getUserId().equals(team.getUserId())) {
            throw new ServiceException("您没有权限修改该数据");
        }
    }

    /**
     * 批量删除组队打卡
     *
     * @param ids 需要删除的组队打卡主键
     * @return 结果
     */
    @Override
    public int deleteTeamCheckinByIds(Long[] ids) {
        for (Long id : ids) {
            checkTeamPre(id);
        }
        return teamCheckinMapper.deleteTeamCheckinByIds(ids);
    }

    /**
     * 删除组队打卡信息
     *
     * @param id 组队打卡主键
     * @return 结果
     */
    @Override
    public int deleteTeamCheckinById(Long id) {
        return teamCheckinMapper.deleteTeamCheckinById(id);
    }

    //endregion
    @Override
    public QueryWrapper<TeamCheckin> getQueryWrapper(TeamCheckinQuery teamCheckinQuery) {
        QueryWrapper<TeamCheckin> queryWrapper = new QueryWrapper<>();
        //如果不使用params可以删除
        Map<String, Object> params = teamCheckinQuery.getParams();
        if (StringUtils.isNull(params)) {
            params = new HashMap<>();
        }
        Long id = teamCheckinQuery.getId();
        queryWrapper.eq(StringUtils.isNotNull(id), "id", id);

        String title = teamCheckinQuery.getTitle();
        queryWrapper.like(StringUtils.isNotEmpty(title), "title", title);

        Date createTime = teamCheckinQuery.getCreateTime();
        queryWrapper.between(StringUtils.isNotNull(params.get("beginCreateTime")) && StringUtils.isNotNull(params.get("endCreateTime")), "create_time", params.get("beginCreateTime"), params.get("endCreateTime"));

        Date updateTime = teamCheckinQuery.getUpdateTime();
        queryWrapper.between(StringUtils.isNotNull(params.get("beginUpdateTime")) && StringUtils.isNotNull(params.get("endUpdateTime")), "update_time", params.get("beginUpdateTime"), params.get("endUpdateTime"));

        return queryWrapper;
    }

    @Override
    public List<TeamCheckinVo> convertVoList(List<TeamCheckin> teamCheckinList) {
        if (StringUtils.isEmpty(teamCheckinList)) {
            return Collections.emptyList();
        }
        return teamCheckinList.stream().map(TeamCheckinVo::objToVo).collect(Collectors.toList());
    }

    /**
     * 导入组队打卡数据
     *
     * @param teamCheckinList 组队打卡数据列表
     * @param isUpdateSupport 是否更新支持，如果已存在，则进行更新数据
     * @param operName        操作用户
     * @return 结果
     */
    @Override
    public String importTeamCheckinData(List<TeamCheckin> teamCheckinList, Boolean isUpdateSupport, String operName) {
        if (StringUtils.isNull(teamCheckinList) || teamCheckinList.size() == 0) {
            throw new ServiceException("导入组队打卡数据不能为空！");
        }
        int successNum = 0;
        int failureNum = 0;
        StringBuilder successMsg = new StringBuilder();
        StringBuilder failureMsg = new StringBuilder();
        for (TeamCheckin teamCheckin : teamCheckinList) {
            try {
                // 验证是否存在这个组队打卡
                Long id = teamCheckin.getId();
                TeamCheckin teamCheckinExist = null;
                if (StringUtils.isNotNull(id)) {
                    teamCheckinExist = teamCheckinMapper.selectTeamCheckinById(id);
                }
                if (StringUtils.isNull(teamCheckinExist)) {
                    BeanValidators.validateWithException(validator, teamCheckin);
                    teamCheckin.setCreateTime(DateUtils.getNowDate());
                    teamCheckinMapper.insertTeamCheckin(teamCheckin);
                    successNum++;
                    String idStr = StringUtils.isNotNull(id) ? id.toString() : "新记录";
                    successMsg.append("<br/>" + successNum + "、组队打卡 " + idStr + " 导入成功");
                } else if (isUpdateSupport) {
                    BeanValidators.validateWithException(validator, teamCheckin);
                    teamCheckin.setUpdateTime(DateUtils.getNowDate());
                    teamCheckinMapper.updateTeamCheckin(teamCheckin);
                    successNum++;
                    successMsg.append("<br/>" + successNum + "、组队打卡 " + id.toString() + " 更新成功");
                } else {
                    failureNum++;
                    String idStr = StringUtils.isNotNull(id) ? id.toString() : "未知";
                    failureMsg.append("<br/>" + failureNum + "、组队打卡 " + idStr + " 已存在");
                }
            } catch (Exception e) {
                failureNum++;
                Long id = teamCheckin.getId();
                String idStr = StringUtils.isNotNull(id) ? id.toString() : "未知";
                String msg = "<br/>" + failureNum + "、组队打卡 " + idStr + " 导入失败：";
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
