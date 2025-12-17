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
import com.lz.manage.mapper.TodoTaskMapper;
import com.lz.manage.model.domain.TodoTask;
import com.lz.manage.model.dto.todoTask.TodoTaskQuery;
import com.lz.manage.model.vo.todoTask.TodoTaskVo;
import com.lz.manage.service.ITodoTaskService;
import com.lz.system.service.ISysUserService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import javax.validation.Validator;
import java.util.*;
import java.util.stream.Collectors;

/**
 * 待办事项Service业务层处理
 *
 * @author ruoyi
 * @date 2025-12-17
 */
@Service
public class TodoTaskServiceImpl extends ServiceImpl<TodoTaskMapper, TodoTask> implements ITodoTaskService {
    private static final Logger log = LoggerFactory.getLogger(TodoTaskServiceImpl.class);

    /**
     * 导入用户数据校验器
     */
    private static Validator validator;

    @Resource
    private TodoTaskMapper todoTaskMapper;

    @Resource
    private ISysUserService sysUserService;

    {
        validator = SpringUtils.getBean(Validator.class);
    }

    //region mybatis代码

    /**
     * 查询待办事项
     *
     * @param id 待办事项主键
     * @return 待办事项
     */
    @Override
    public TodoTask selectTodoTaskById(Long id) {
        return todoTaskMapper.selectTodoTaskById(id);
    }

    /**
     * 查询待办事项列表
     *
     * @param todoTask 待办事项
     * @return 待办事项
     */
    @DataScope(deptAlias = "tb_todo_task", userAlias = "tb_todo_task")
    @Override
    public List<TodoTask> selectTodoTaskList(TodoTask todoTask) {
        List<TodoTask> todoTasks = todoTaskMapper.selectTodoTaskList(todoTask);
        for (TodoTask info : todoTasks) {
            SysUser sysUser = sysUserService.selectUserById(info.getUserId());
            if (StringUtils.isNotNull(sysUser)) {
                info.setUserName(sysUser.getUserName());
            }
        }
        return todoTasks;
    }

    /**
     * 新增待办事项
     *
     * @param todoTask 待办事项
     * @return 结果
     */
    @Override
    public int insertTodoTask(TodoTask todoTask) {
        todoTask.setUserId(SecurityUtils.getUserId());
        Date nowDate = DateUtils.getNowDate();
        todoTask.setUpdateTime(nowDate);
        todoTask.setCreateTime(nowDate);
        return todoTaskMapper.insertTodoTask(todoTask);
    }

    /**
     * 修改待办事项
     *
     * @param todoTask 待办事项
     * @return 结果
     */
    @Override
    public int updateTodoTask(TodoTask todoTask) {
        todoTask.setUpdateTime(DateUtils.getNowDate());
        return todoTaskMapper.updateTodoTask(todoTask);
    }

    /**
     * 批量删除待办事项
     *
     * @param ids 需要删除的待办事项主键
     * @return 结果
     */
    @Override
    public int deleteTodoTaskByIds(Long[] ids) {
        return todoTaskMapper.deleteTodoTaskByIds(ids);
    }

    /**
     * 删除待办事项信息
     *
     * @param id 待办事项主键
     * @return 结果
     */
    @Override
    public int deleteTodoTaskById(Long id) {
        return todoTaskMapper.deleteTodoTaskById(id);
    }

    //endregion
    @Override
    public QueryWrapper<TodoTask> getQueryWrapper(TodoTaskQuery todoTaskQuery) {
        QueryWrapper<TodoTask> queryWrapper = new QueryWrapper<>();
        //如果不使用params可以删除
        Map<String, Object> params = todoTaskQuery.getParams();
        if (StringUtils.isNull(params)) {
            params = new HashMap<>();
        }
        Long id = todoTaskQuery.getId();
        queryWrapper.eq(StringUtils.isNotNull(id), "id", id);

        String title = todoTaskQuery.getTitle();
        queryWrapper.like(StringUtils.isNotEmpty(title), "title", title);

        Date planTime = todoTaskQuery.getPlanTime();
        queryWrapper.eq(StringUtils.isNotNull(planTime), "plan_time", planTime);

        String priority = todoTaskQuery.getPriority();
        queryWrapper.eq(StringUtils.isNotEmpty(priority), "priority", priority);

        String status = todoTaskQuery.getStatus();
        queryWrapper.eq(StringUtils.isNotEmpty(status), "status", status);

        Date createTime = todoTaskQuery.getCreateTime();
        queryWrapper.between(StringUtils.isNotNull(params.get("beginCreateTime")) && StringUtils.isNotNull(params.get("endCreateTime")), "create_time", params.get("beginCreateTime"), params.get("endCreateTime"));

        Date updateTime = todoTaskQuery.getUpdateTime();
        queryWrapper.between(StringUtils.isNotNull(params.get("beginUpdateTime")) && StringUtils.isNotNull(params.get("endUpdateTime")), "update_time", params.get("beginUpdateTime"), params.get("endUpdateTime"));

        return queryWrapper;
    }

    @Override
    public List<TodoTaskVo> convertVoList(List<TodoTask> todoTaskList) {
        if (StringUtils.isEmpty(todoTaskList)) {
            return Collections.emptyList();
        }
        return todoTaskList.stream().map(TodoTaskVo::objToVo).collect(Collectors.toList());
    }

    /**
     * 导入待办事项数据
     *
     * @param todoTaskList    待办事项数据列表
     * @param isUpdateSupport 是否更新支持，如果已存在，则进行更新数据
     * @param operName        操作用户
     * @return 结果
     */
    @Override
    public String importTodoTaskData(List<TodoTask> todoTaskList, Boolean isUpdateSupport, String operName) {
        if (StringUtils.isNull(todoTaskList) || todoTaskList.size() == 0) {
            throw new ServiceException("导入待办事项数据不能为空！");
        }
        int successNum = 0;
        int failureNum = 0;
        StringBuilder successMsg = new StringBuilder();
        StringBuilder failureMsg = new StringBuilder();
        for (TodoTask todoTask : todoTaskList) {
            try {
                // 验证是否存在这个待办事项
                Long id = todoTask.getId();
                TodoTask todoTaskExist = null;
                if (StringUtils.isNotNull(id)) {
                    todoTaskExist = todoTaskMapper.selectTodoTaskById(id);
                }
                if (StringUtils.isNull(todoTaskExist)) {
                    BeanValidators.validateWithException(validator, todoTask);
                    todoTask.setCreateTime(DateUtils.getNowDate());
                    todoTaskMapper.insertTodoTask(todoTask);
                    successNum++;
                    String idStr = StringUtils.isNotNull(id) ? id.toString() : "新记录";
                    successMsg.append("<br/>").append(successNum).append("、待办事项 ").append(idStr).append(" 导入成功");
                } else if (isUpdateSupport) {
                    BeanValidators.validateWithException(validator, todoTask);
                    todoTask.setUpdateTime(DateUtils.getNowDate());
                    todoTaskMapper.updateTodoTask(todoTask);
                    successNum++;
                    successMsg.append("<br/>").append(successNum).append("、待办事项 ").append(id.toString()).append(" 更新成功");
                } else {
                    failureNum++;
                    String idStr = id.toString();
                    failureMsg.append("<br/>").append(failureNum).append("、待办事项 ").append(idStr).append(" 已存在");
                }
            } catch (Exception e) {
                failureNum++;
                Long id = todoTask.getId();
                String idStr = StringUtils.isNotNull(id) ? id.toString() : "未知";
                String msg = "<br/>" + failureNum + "、待办事项 " + idStr + " 导入失败：";
                failureMsg.append(msg).append(e.getMessage());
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
