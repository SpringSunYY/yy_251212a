package com.lz.manage.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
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
import com.lz.manage.mapper.TeamMembersMapper;
import com.lz.manage.model.domain.Team;
import com.lz.manage.model.domain.TeamMembers;
import com.lz.manage.model.dto.teamMembers.TeamMembersQuery;
import com.lz.manage.model.vo.teamMembers.TeamMembersVo;
import com.lz.manage.service.ITeamMembersService;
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
 * 队员Service业务层处理
 *
 * @author ruoyi
 * @date 2025-12-17
 */
@Service
public class TeamMembersServiceImpl extends ServiceImpl<TeamMembersMapper, TeamMembers> implements ITeamMembersService {
    private static final Logger log = LoggerFactory.getLogger(TeamMembersServiceImpl.class);

    /**
     * 导入用户数据校验器
     */
    private static Validator validator;

    @Resource
    private TeamMembersMapper teamMembersMapper;

    @Resource
    private ISysUserService sysUserService;

    @Resource
    private TeamMapper teamMapper;

    {
        validator = SpringUtils.getBean(Validator.class);
    }

    //region mybatis代码

    /**
     * 查询队员
     *
     * @param id 队员主键
     * @return 队员
     */
    @Override
    public TeamMembers selectTeamMembersById(Long id) {
        return teamMembersMapper.selectTeamMembersById(id);
    }

    /**
     * 查询队员列表
     *
     * @param teamMembers 队员
     * @return 队员
     */
    @Override
    public List<TeamMembers> selectTeamMembersList(TeamMembers teamMembers) {
        List<TeamMembers> members = teamMembersMapper.selectTeamMembersList(teamMembers);
        for (TeamMembers info : members) {
            SysUser sysUser = sysUserService.selectUserById(info.getUserId());
            if (StringUtils.isNotNull(sysUser)) {
                info.setUserName(sysUser.getUserName());
            }
            Team team = teamMapper.selectTeamById(info.getTeamId());
            if (StringUtils.isNotNull(team)) {
                info.setTeamName(team.getName());
            }
        }
        return members;
    }

    /**
     * 新增队员
     *
     * @param teamMembers 队员
     * @return 结果
     */
    @Override
    public int insertTeamMembers(TeamMembers teamMembers) {
        //如果队员已经进入队伍中
        List<TeamMembers> list = this.list(new LambdaQueryWrapper<TeamMembers>()
                .eq(TeamMembers::getTeamId, teamMembers.getTeamId())
                .eq(TeamMembers::getUserId, teamMembers.getUserId()));
        if (StringUtils.isNotEmpty(list)) {
            throw new ServiceException("该队员已经进入该队伍中");
        }
        teamMembers.setCreateTime(DateUtils.getNowDate());
        return teamMembersMapper.insertTeamMembers(teamMembers);
    }

    /**
     * 修改队员
     *
     * @param teamMembers 队员
     * @return 结果
     */
    @Override
    public int updateTeamMembers(TeamMembers teamMembers) {
        checkPre(teamMembers.getId());
        return teamMembersMapper.updateTeamMembers(teamMembers);
    }

    private void checkPre(Long id) {
        TeamMembers teamMembers = this.selectTeamMembersById(id);
        if (StringUtils.isNull(teamMembers)) {
            throw new ServiceException("该队员不存在");
        }
        if (!SecurityUtils.hasPermi("manage:team:all")&&!SecurityUtils.getUserId().equals(teamMembers.getUserId())){
            throw new ServiceException("您没有权限修改该数据");
        }
    }

    /**
     * 批量删除队员
     *
     * @param ids 需要删除的队员主键
     * @return 结果
     */
    @Override
    public int deleteTeamMembersByIds(Long[] ids) {
        for (Long id : ids) {
            checkPre(id);
        }
        return teamMembersMapper.deleteTeamMembersByIds(ids);
    }

    /**
     * 删除队员信息
     *
     * @param id 队员主键
     * @return 结果
     */
    @Override
    public int deleteTeamMembersById(Long id) {
        return teamMembersMapper.deleteTeamMembersById(id);
    }

    //endregion
    @Override
    public QueryWrapper<TeamMembers> getQueryWrapper(TeamMembersQuery teamMembersQuery) {
        QueryWrapper<TeamMembers> queryWrapper = new QueryWrapper<>();
        //如果不使用params可以删除
        Map<String, Object> params = teamMembersQuery.getParams();
        if (StringUtils.isNull(params)) {
            params = new HashMap<>();
        }
        return queryWrapper;
    }

    @Override
    public List<TeamMembersVo> convertVoList(List<TeamMembers> teamMembersList) {
        if (StringUtils.isEmpty(teamMembersList)) {
            return Collections.emptyList();
        }
        return teamMembersList.stream().map(TeamMembersVo::objToVo).collect(Collectors.toList());
    }

    /**
     * 导入队员数据
     *
     * @param teamMembersList 队员数据列表
     * @param isUpdateSupport 是否更新支持，如果已存在，则进行更新数据
     * @param operName        操作用户
     * @return 结果
     */
    @Override
    public String importTeamMembersData(List<TeamMembers> teamMembersList, Boolean isUpdateSupport, String operName) {
        if (StringUtils.isNull(teamMembersList) || teamMembersList.size() == 0) {
            throw new ServiceException("导入队员数据不能为空！");
        }
        int successNum = 0;
        int failureNum = 0;
        StringBuilder successMsg = new StringBuilder();
        StringBuilder failureMsg = new StringBuilder();
        for (TeamMembers teamMembers : teamMembersList) {
            try {
                // 验证是否存在这个队员
                Long id = teamMembers.getId();
                TeamMembers teamMembersExist = null;
                if (StringUtils.isNotNull(id)) {
                    teamMembersExist = teamMembersMapper.selectTeamMembersById(id);
                }
                if (StringUtils.isNull(teamMembersExist)) {
                    BeanValidators.validateWithException(validator, teamMembers);
                    teamMembersMapper.insertTeamMembers(teamMembers);
                    successNum++;
                    String idStr = StringUtils.isNotNull(id) ? id.toString() : "新记录";
                    successMsg.append("<br/>" + successNum + "、队员 " + idStr + " 导入成功");
                } else if (isUpdateSupport) {
                    BeanValidators.validateWithException(validator, teamMembers);
                    teamMembersMapper.updateTeamMembers(teamMembers);
                    successNum++;
                    successMsg.append("<br/>" + successNum + "、队员 " + id.toString() + " 更新成功");
                } else {
                    failureNum++;
                    String idStr = StringUtils.isNotNull(id) ? id.toString() : "未知";
                    failureMsg.append("<br/>" + failureNum + "、队员 " + idStr + " 已存在");
                }
            } catch (Exception e) {
                failureNum++;
                Long id = teamMembers.getId();
                String idStr = StringUtils.isNotNull(id) ? id.toString() : "未知";
                String msg = "<br/>" + failureNum + "、队员 " + idStr + " 导入失败：";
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
