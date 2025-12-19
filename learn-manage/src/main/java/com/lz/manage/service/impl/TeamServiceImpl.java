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
import com.lz.manage.mapper.TeamMapper;
import com.lz.manage.model.domain.Team;
import com.lz.manage.model.domain.TeamMembers;
import com.lz.manage.model.dto.team.TeamQuery;
import com.lz.manage.model.vo.team.TeamVo;
import com.lz.manage.service.ITeamMembersService;
import com.lz.manage.service.ITeamService;
import com.lz.system.service.ISysUserService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;
import javax.validation.Validator;
import java.util.*;
import java.util.stream.Collectors;

/**
 * 组队Service业务层处理
 *
 * @author ruoyi
 * @date 2025-12-17
 */
@Service
public class TeamServiceImpl extends ServiceImpl<TeamMapper, Team> implements ITeamService {
    private static final Logger log = LoggerFactory.getLogger(TeamServiceImpl.class);

    /**
     * 导入用户数据校验器
     */
    private static Validator validator;

    @Resource
    private TeamMapper teamMapper;

    @Resource
    private ISysUserService sysUserService;

    @Resource
    private ITeamMembersService teamMembersService;

    {
        validator = SpringUtils.getBean(Validator.class);
    }

    //region mybatis代码

    /**
     * 查询组队
     *
     * @param id 组队主键
     * @return 组队
     */
    @Override
    public Team selectTeamById(Long id) {
        return teamMapper.selectTeamById(id);
    }

    /**
     * 查询组队列表
     *
     * @param team 组队
     * @return 组队
     */
    @Override
    public List<Team> selectTeamList(Team team) {
        List<Team> teams = teamMapper.selectTeamList(team);
        for (Team info : teams) {
            SysUser sysUser = sysUserService.selectUserById(info.getUserId());
            if (StringUtils.isNotNull(sysUser)) {
                info.setUserName(sysUser.getUserName());
            }
        }
        return teams;
    }

    /**
     * 新增组队
     *
     * @param team 组队
     * @return 结果
     */
    @Override
    public int insertTeam(Team team) {
        team.setUserId(SecurityUtils.getUserId());
        team.setCreateTime(DateUtils.getNowDate());
        int i = teamMapper.insertTeam(team);
        //添加一条队员信息
        TeamMembers teamMembers = new TeamMembers();
        teamMembers.setTeamId(team.getId());
        teamMembers.setUserId(team.getUserId());
        teamMembersService.insertTeamMembers(teamMembers);
        return i;
    }

    /**
     * 修改组队
     *
     * @param team 组队
     * @return 结果
     */
    @Override
    public int updateTeam(Team team) {
        checkPre( team.getId());
        return teamMapper.updateTeam(team);
    }

    private void checkPre(Long id) {
        Team team = this.selectTeamById(id);
        if (StringUtils.isNull(team)) {
            throw new ServiceException("该组队不存在");
        }
        if (!SecurityUtils.hasPermi("manage:team:all")&&!team.getUserId().equals(SecurityUtils.getUserId())) {
            throw new ServiceException("无权限修改");
        }
    }

    /**
     * 批量删除组队
     *
     * @param ids 需要删除的组队主键
     * @return 结果
     */
    @Override
    public int deleteTeamByIds(Long[] ids) {
        return teamMapper.deleteTeamByIds(ids);
    }

    /**
     * 删除组队信息
     *
     * @param id 组队主键
     * @return 结果
     */
    @Override
    public int deleteTeamById(Long id) {
        return teamMapper.deleteTeamById(id);
    }

    //endregion
    @Override
    public QueryWrapper<Team> getQueryWrapper(TeamQuery teamQuery) {
        QueryWrapper<Team> queryWrapper = new QueryWrapper<>();
        //如果不使用params可以删除
        Map<String, Object> params = teamQuery.getParams();
        if (StringUtils.isNull(params)) {
            params = new HashMap<>();
        }
        Long id = teamQuery.getId();
        queryWrapper.eq(StringUtils.isNotNull(id), "id", id);

        String name = teamQuery.getName();
        queryWrapper.like(StringUtils.isNotEmpty(name), "name", name);

        Date createTime = teamQuery.getCreateTime();
        queryWrapper.between(StringUtils.isNotNull(params.get("beginCreateTime")) && StringUtils.isNotNull(params.get("endCreateTime")), "create_time", params.get("beginCreateTime"), params.get("endCreateTime"));

        return queryWrapper;
    }

    @Override
    public List<TeamVo> convertVoList(List<Team> teamList) {
        if (StringUtils.isEmpty(teamList)) {
            return Collections.emptyList();
        }
        return teamList.stream().map(TeamVo::objToVo).collect(Collectors.toList());
    }

    /**
     * 导入组队数据
     *
     * @param teamList        组队数据列表
     * @param isUpdateSupport 是否更新支持，如果已存在，则进行更新数据
     * @param operName        操作用户
     * @return 结果
     */
    @Override
    public String importTeamData(List<Team> teamList, Boolean isUpdateSupport, String operName) {
        if (StringUtils.isNull(teamList) || teamList.size() == 0) {
            throw new ServiceException("导入组队数据不能为空！");
        }
        int successNum = 0;
        int failureNum = 0;
        StringBuilder successMsg = new StringBuilder();
        StringBuilder failureMsg = new StringBuilder();
        for (Team team : teamList) {
            try {
                // 验证是否存在这个组队
                Long id = team.getId();
                Team teamExist = null;
                if (StringUtils.isNotNull(id)) {
                    teamExist = teamMapper.selectTeamById(id);
                }
                if (StringUtils.isNull(teamExist)) {
                    BeanValidators.validateWithException(validator, team);
                    team.setCreateTime(DateUtils.getNowDate());
                    teamMapper.insertTeam(team);
                    successNum++;
                    String idStr = StringUtils.isNotNull(id) ? id.toString() : "新记录";
                    successMsg.append("<br/>" + successNum + "、组队 " + idStr + " 导入成功");
                } else if (isUpdateSupport) {
                    BeanValidators.validateWithException(validator, team);
                    teamMapper.updateTeam(team);
                    successNum++;
                    successMsg.append("<br/>" + successNum + "、组队 " + id.toString() + " 更新成功");
                } else {
                    failureNum++;
                    String idStr = StringUtils.isNotNull(id) ? id.toString() : "未知";
                    failureMsg.append("<br/>" + failureNum + "、组队 " + idStr + " 已存在");
                }
            } catch (Exception e) {
                failureNum++;
                Long id = team.getId();
                String idStr = StringUtils.isNotNull(id) ? id.toString() : "未知";
                String msg = "<br/>" + failureNum + "、组队 " + idStr + " 导入失败：";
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
