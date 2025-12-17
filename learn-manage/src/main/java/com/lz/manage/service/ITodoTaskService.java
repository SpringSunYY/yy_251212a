package com.lz.manage.service;

import java.util.List;
import com.lz.manage.model.domain.TodoTask;
import com.lz.manage.model.vo.todoTask.TodoTaskVo;
import com.lz.manage.model.dto.todoTask.TodoTaskQuery;

import com.baomidou.mybatisplus.extension.service.IService;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
/**
 * 待办事项Service接口
 * 
 * @author ruoyi
 * @date 2025-12-17
 */
public interface ITodoTaskService extends IService<TodoTask>
{
    //region mybatis代码
    /**
     * 查询待办事项
     * 
     * @param id 待办事项主键
     * @return 待办事项
     */
    public TodoTask selectTodoTaskById(Long id);

    /**
     * 查询待办事项列表
     * 
     * @param todoTask 待办事项
     * @return 待办事项集合
     */
    public List<TodoTask> selectTodoTaskList(TodoTask todoTask);

    /**
     * 新增待办事项
     * 
     * @param todoTask 待办事项
     * @return 结果
     */
    public int insertTodoTask(TodoTask todoTask);

    /**
     * 修改待办事项
     * 
     * @param todoTask 待办事项
     * @return 结果
     */
    public int updateTodoTask(TodoTask todoTask);

    /**
     * 批量删除待办事项
     * 
     * @param ids 需要删除的待办事项主键集合
     * @return 结果
     */
    public int deleteTodoTaskByIds(Long[] ids);

    /**
     * 删除待办事项信息
     * 
     * @param id 待办事项主键
     * @return 结果
     */
    public int deleteTodoTaskById(Long id);
    //endregion
    /**
     * 获取查询条件
     *
     * @param todoTaskQuery 查询条件对象
     * @return 查询条件
     */
    QueryWrapper<TodoTask> getQueryWrapper(TodoTaskQuery todoTaskQuery);

    /**
     * 转换vo
     *
     * @param todoTaskList TodoTask集合
     * @return TodoTaskVO集合
     */
    List<TodoTaskVo> convertVoList(List<TodoTask> todoTaskList);

    /**
     * 导入待办事项数据
     *
     * @param todoTaskList 待办事项数据列表
     * @param isUpdateSupport 是否更新支持，如果已存在，则进行更新数据
     * @param operName 操作用户
     * @return 结果
     */
    public String importTodoTaskData(List<TodoTask> todoTaskList, Boolean isUpdateSupport, String operName);
}
